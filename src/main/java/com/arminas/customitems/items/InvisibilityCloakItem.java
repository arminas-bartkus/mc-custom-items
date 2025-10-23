package com.arminas.customitems.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;

import java.util.List;

public class InvisibilityCloakItem extends Item {
    
    public InvisibilityCloakItem(Settings settings) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(EquipmentSlot.CHEST)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_LEATHER)
                .build()
        ).maxCount(1)); // Add max count 1 so it's clear it's special
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (entity instanceof PlayerEntity player) {
            if (player.getEquippedStack(EquipmentSlot.CHEST).getItem() == this) {
                long timeOfDay = world.getTimeOfDay() % 24000;
                boolean isNight = timeOfDay >= 13000 && timeOfDay <= 23000;
                
                if (isNight) {
                    // Make player invisible (syncs to all clients automatically)
                    player.setInvisible(true);
                    
                    // Make mobs forget about player
                    List<MobEntity> nearbyMobs = world.getEntitiesByClass(
                        MobEntity.class,
                        Box.of(player.getPos(), 32, 32, 32),
                        mob -> mob.getTarget() == player
                    );
                    
                    for (MobEntity mob : nearbyMobs) {
                        mob.setTarget(null);
                    }
                } else {
                    player.setInvisible(false);
                }
            } else {
                player.setInvisible(false);
            }
        }
        super.inventoryTick(stack, world, entity, slot);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }
}