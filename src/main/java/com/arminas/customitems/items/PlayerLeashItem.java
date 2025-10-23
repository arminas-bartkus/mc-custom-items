package com.arminas.customitems.items;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerLeashItem extends Item {
    
    // Track active leashes: leashed player UUID -> leash holder UUID
    private static final Map<UUID, LeashData> activeLeashes = new HashMap<>();
    // Track cooldowns: holder UUID -> map of target UUID -> cooldown end time
    private static final Map<UUID, Map<UUID, Long>> leashCooldowns = new HashMap<>();
    
    private static class LeashData {
        UUID holderUuid;
        long startTime;
        
        LeashData(UUID holderUuid, long startTime) {
            this.holderUuid = holderUuid;
            this.startTime = startTime;
        }
    }

    public PlayerLeashItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        if (entity instanceof PlayerEntity target && !user.getWorld().isClient) {
            if (target == user) {
                user.sendMessage(Text.literal("§cYou cannot chain yourself!"), true);
                return ActionResult.FAIL;
            }
            
            if (target.isSpectator()) {
                user.sendMessage(Text.literal("§cYou cannot chain spectators!"), true);
                return ActionResult.FAIL;
            }
            
            // Check if already leashed
            if (activeLeashes.containsKey(target.getUuid())) {
                user.sendMessage(Text.literal("§cThis player is already chained!"), true);
                return ActionResult.FAIL;
            }
            
            // Check cooldown
            Map<UUID, Long> userCooldowns = leashCooldowns.get(user.getUuid());
            if (userCooldowns != null) {
                Long cooldownEnd = userCooldowns.get(target.getUuid());
                if (cooldownEnd != null && System.currentTimeMillis() < cooldownEnd) {
                    long remainingSeconds = (cooldownEnd - System.currentTimeMillis()) / 1000;
                    user.sendMessage(Text.literal("§cYou must wait " + remainingSeconds + " seconds before chaining up " + target.getName().getString() + " again!"), true);
                    return ActionResult.FAIL;
                }
            }
            
            // Apply leash
            activeLeashes.put(target.getUuid(), new LeashData(user.getUuid(), System.currentTimeMillis()));
            
            // Consume the item
            if (!user.isCreative()) {
                stack.decrement(1);
            }
            
            user.sendMessage(Text.literal("§eYou have chained " + target.getName().getString() + "!"), true);
            target.sendMessage(Text.literal("§c" + user.getName().getString() + " has leashed you!"), true);
            
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }
    
    // Call this method from a tick event (you'll need to register this in your main mod class)
    public static void tickLeashes(ServerPlayerEntity player) {
        UUID playerUuid = player.getUuid();
        LeashData leashData = activeLeashes.get(playerUuid);
        
        if (leashData != null) {
            long elapsed = System.currentTimeMillis() - leashData.startTime;
            
            // Break leash after 30 seconds (30000ms)
            if (elapsed > 30000) {
                activeLeashes.remove(playerUuid);
                player.sendMessage(Text.literal("§aYou have been unchained!"), true);
                
                ServerPlayerEntity holder = player.getServer().getPlayerManager().getPlayer(leashData.holderUuid);
                if (holder != null) {
                    holder.sendMessage(Text.literal("§eYour chain on " + player.getName().getString() + " broke!"), true);
                    
                    // Give the leash back
                    ItemStack leashStack = new ItemStack(net.minecraft.registry.Registries.ITEM.get(
                        net.minecraft.util.Identifier.of("customitems", "player_leash")));
                    holder.giveItemStack(leashStack);
                    
                    // Set cooldown (10 seconds = 10000ms)
                    leashCooldowns.computeIfAbsent(holder.getUuid(), k -> new HashMap<>())
                        .put(playerUuid, System.currentTimeMillis() + 10000);
                }
                return;
            }
            
            // Get the holder
            ServerPlayerEntity holder = player.getServer().getPlayerManager().getPlayer(leashData.holderUuid);
            
            if (holder == null || holder.isSpectator() || !holder.isAlive()) {
                // Holder left, died, or became spectator - break leash and return item
                activeLeashes.remove(playerUuid);
                player.sendMessage(Text.literal("§aYou have been unchained!"), true);
                
                // Return the item if holder is still online (died or became spectator)
                if (holder != null && !holder.isAlive()) {
                    ItemStack leashStack = new ItemStack(net.minecraft.registry.Registries.ITEM.get(
                        net.minecraft.util.Identifier.of("customitems", "player_leash")));
                    holder.giveItemStack(leashStack);
                }
                return;
            }
            
            // Calculate distance
            double distance = player.getPos().distanceTo(holder.getPos());
            
            // If too far (more than 10 blocks), teleport the leashed player to holder
            if (distance > 10.0) {
                Vec3d holderPos = holder.getPos();
                player.teleport((net.minecraft.server.world.ServerWorld) player.getWorld(), 
                    holderPos.x, holderPos.y, holderPos.z, 
                    java.util.Set.of(), player.getYaw(), player.getPitch(), true);
            } else if (distance > 5) {
                // Pull the player towards the holder
                Vec3d direction = holder.getPos().subtract(player.getPos()).normalize();
                Vec3d newVelocity = direction.multiply(0.5);
                player.setVelocity(newVelocity.x, newVelocity.y, newVelocity.z);
                player.velocityModified = true;
            }
            
            // Completely freeze the player in place
            player.setVelocity(0, player.getVelocity().y, 0); // Keep Y velocity for gravity
            player.velocityModified = true;
            
            // Teleport them to follow the holder
            Vec3d holderPos = holder.getPos();
            player.teleport((net.minecraft.server.world.ServerWorld) player.getWorld(), 
                holderPos.x, holderPos.y, holderPos.z, 
                java.util.Set.of(), holder.getYaw(), holder.getPitch(), true);
        }
    }
    
    // Helper method to manually break a leash
    public static void breakLeash(UUID playerUuid) {
        activeLeashes.remove(playerUuid);
    }
    
    // Check if a player is leashed
    public static boolean isLeashed(UUID playerUuid) {
        return activeLeashes.containsKey(playerUuid);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}