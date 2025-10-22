package com.arminas.customitems.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Set;

public class MagicMirrorItem extends Item {
    // Minecraft time: 1 day = 24000 ticks, 5 days = 120000 ticks
    private static final long COOLDOWN_TICKS = 72000; // 5 in-game days (24000 ticks per day)
    
    public MagicMirrorItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        BlockPos pos = context.getBlockPos().up();
        
        if (player != null && player.isSneaking()) {
            // Set the location
            if (!world.isClient) {
                NbtCompound nbt = new NbtCompound();
                nbt.putInt("x", pos.getX());
                nbt.putInt("y", pos.getY());
                nbt.putInt("z", pos.getZ());
                nbt.putString("dimension", world.getRegistryKey().getValue().toString());
                
                stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
                
                player.sendMessage(Text.literal("§d✦ Portal location set! ✦"), true);
                world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_ENCHANTMENT_TABLE_USE, SoundCategory.PLAYERS, 1.0f, 1.0f);
            }
            return ActionResult.SUCCESS;
        }
        
        return ActionResult.PASS;
    }

    @Override
    public ActionResult use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        
        if (!world.isClient && player instanceof ServerPlayerEntity serverPlayer) {
            NbtComponent customData = stack.get(DataComponentTypes.CUSTOM_DATA);
            
            if (customData == null || customData.copyNbt().isEmpty()) {
                player.sendMessage(Text.literal("§cNo location set! Sneak + right-click on a block to set."), true);
                return ActionResult.FAIL;
            }
            
            NbtCompound nbt = customData.copyNbt();
            long lastUsed = nbt.getLong("lastUsed").orElse(0L);
            long currentAge = ((ServerWorld) world).getTimeOfDay(); // Use world age instead of time
            
            if (currentAge - lastUsed < COOLDOWN_TICKS) {
                long remainingTicks = COOLDOWN_TICKS - (currentAge - lastUsed);
                long remainingDays = remainingTicks / 24000;
                long remainingHours = (remainingTicks % 24000) / 1000;
                player.sendMessage(Text.literal("§cMirror is recharging! " + remainingDays + " days, " + remainingHours + " hours remaining."), true);
                return ActionResult.FAIL;
            }
            
            int x = nbt.getInt("x").orElse(0);
            int y = nbt.getInt("y").orElse(64);
            int z = nbt.getInt("z").orElse(0);
            String dimension = nbt.getString("dimension").orElse("");
            
            // Teleport
            world.playSound(null, player.getBlockPos(), SoundEvents.ITEM_CHORUS_FRUIT_TELEPORT, SoundCategory.PLAYERS, 1.0f, 1.0f);
            serverPlayer.teleport((ServerWorld) world, x + 0.5, y, z + 0.5, Set.of(), player.getYaw(), player.getPitch(), false);
            world.playSound(null, new BlockPos(x, y, z), SoundEvents.ITEM_CHORUS_FRUIT_TELEPORT, SoundCategory.PLAYERS, 1.0f, 1.0f);
            
            // Set cooldown using world age
            nbt.putLong("lastUsed", currentAge);
            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
            
            player.sendMessage(Text.literal("§d✦ Teleported! Mirror will recharge in 5 days. ✦"), true);
            
            return ActionResult.SUCCESS;
        }
        
        return ActionResult.PASS;
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}