package com.arminas.customitems.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RainCurseHelmetItem extends Item {
    
    // Track when we last announced for each player to avoid spam
    private static final Map<UUID, Long> lastAnnouncement = new HashMap<>();
    private static final long ANNOUNCEMENT_COOLDOWN = 12000; // 10 minutes (same as rain duration)

    public RainCurseHelmetItem(Settings settings) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(EquipmentSlot.HEAD)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_IRON)
                .build()
        ));
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (entity instanceof ServerPlayerEntity player) {
            if (player.getEquippedStack(EquipmentSlot.HEAD).getItem() == this) {
                long currentTime = world.getTime();
                UUID playerId = player.getUuid();
                
                // Check if we should announce
                boolean shouldAnnounce = !lastAnnouncement.containsKey(playerId) 
                    || (currentTime - lastAnnouncement.get(playerId)) >= ANNOUNCEMENT_COOLDOWN;
                
                // Make it rain
                if (!world.isRaining()) {
                    world.setWeather(0, 12000, true, true);
                    shouldAnnounce = true; // Always announce when rain starts
                } else {
                    // Keep extending the rain duration
                    world.setWeather(0, 12000, true, true);
                }
                
                // Broadcast announcement to all players
                if (shouldAnnounce) {
                    Text announcement = Text.literal("")
                        .append(Text.literal(player.getName().getString()).formatted(Formatting.GOLD, Formatting.BOLD))
                        .append(Text.literal(" is making it rain, ").formatted(Formatting.YELLOW))
                        .append(Text.literal("KILL THEM").formatted(Formatting.DARK_RED, Formatting.BOLD));
        
                    // Send to all players on the server
                    for (ServerPlayerEntity onlinePlayer : world.getServer().getPlayerManager().getPlayerList()) {
                        onlinePlayer.sendMessage(announcement, false);
                    }
                    
                    // Update last announcement time
                    lastAnnouncement.put(playerId, currentTime);
                }
            } else {
                // Player removed the helmet, remove from tracking
                lastAnnouncement.remove(player.getUuid());
            }
        }
        
        super.inventoryTick(stack, world, entity, slot);
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}