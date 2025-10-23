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

public class RainCurseHelmetItem extends Item {

    public RainCurseHelmetItem(Settings settings) {
        super(settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (entity instanceof ServerPlayerEntity player) {
            if (player.getEquippedStack(EquipmentSlot.HEAD).getItem() == this) {
                // Make it rain and keep extending the rain duration
                if (!world.isRaining()) {
                    world.setWeather(0, 12000, true, true);
                } else {
                    // Keep extending the rain duration
                    world.setWeather(0, 12000, true, true);
                }
            }
        }
        
        super.inventoryTick(stack, world, entity, slot);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}