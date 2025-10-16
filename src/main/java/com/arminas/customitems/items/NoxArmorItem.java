package com.arminas.customitems.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.GameMode;

public class NoxArmorItem extends Item {
    private final EquipmentSlot slot;
    
    public NoxArmorItem(EquipmentSlot slot, Settings settings) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(slot)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE)
                .build()
        ));
        this.slot = slot;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (!(entity instanceof ServerPlayerEntity player)) {
            super.inventoryTick(stack, world, entity, slot);
            return;
        }
        
        // Check if wearing full set
        if (isWearingFullSet(player)) {
            // Give permanent Speed II
            player.addStatusEffect(new StatusEffectInstance(
                StatusEffects.SPEED, 
                40, 
                1, // Level 1 = Speed II
                false, 
                false, 
                true
            ));
            
            // Enable creative flight (but keep in survival mode)
            if (!player.getAbilities().allowFlying && player.interactionManager.getGameMode() == GameMode.SURVIVAL) {
                player.getAbilities().allowFlying = true;
                player.sendAbilitiesUpdate();
            }
        } else {
            // Remove flight when not wearing full set (but only if in survival)
            if (player.getAbilities().allowFlying && 
                player.interactionManager.getGameMode() == GameMode.SURVIVAL &&
                !player.getAbilities().creativeMode) {
                player.getAbilities().allowFlying = false;
                player.getAbilities().flying = false;
                player.sendAbilitiesUpdate();
            }
        }
        
        super.inventoryTick(stack, world, entity, slot);
    }
    
    private boolean isWearingFullSet(PlayerEntity player) {
        ItemStack helmet = player.getEquippedStack(EquipmentSlot.HEAD);
        ItemStack chestplate = player.getEquippedStack(EquipmentSlot.CHEST);
        ItemStack leggings = player.getEquippedStack(EquipmentSlot.LEGS);
        ItemStack boots = player.getEquippedStack(EquipmentSlot.FEET);
        
        return helmet.getItem() instanceof NoxArmorItem &&
               chestplate.getItem() instanceof NoxArmorItem &&
               leggings.getItem() instanceof NoxArmorItem &&
               boots.getItem() instanceof NoxArmorItem;
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}