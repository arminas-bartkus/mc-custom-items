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
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;

public class NightVisionCrownItem extends Item {

    public NightVisionCrownItem(Settings settings) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(EquipmentSlot.HEAD)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_GOLD)
                .build()
        ));
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (entity instanceof PlayerEntity player) {
            if (player.getEquippedStack(EquipmentSlot.HEAD).getItem() == this) {
                player.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.NIGHT_VISION,
                    400,
                    0,
                    false,
                    false,
                    true
                ));
            }
        }
        super.inventoryTick(stack, world, entity, slot);
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}