package com.arminas.customitems.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class LevitationBootsItem extends Item {
    private static final Identifier SPEED_MODIFIER_ID = Identifier.of("customitems", "boots_speed");

    public LevitationBootsItem(Settings settings) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(EquipmentSlot.FEET)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND)
                .build()
        ));
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (!(entity instanceof PlayerEntity player)) return;

        boolean wearing = player.getEquippedStack(EquipmentSlot.FEET).getItem() == this;
        EntityAttributeInstance speedAttr = player.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
        EntityAttributeInstance stepHeightAttr = player.getAttributeInstance(EntityAttributes.STEP_HEIGHT);

        if (wearing) {
            // Speed boost (horse-like speed)
            if (speedAttr != null && !speedAttr.hasModifier(SPEED_MODIFIER_ID)) {
                speedAttr.addTemporaryModifier(new EntityAttributeModifier(
                    SPEED_MODIFIER_ID,
                    0.2, // 20% speed boost
                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                ));
            }

            // Step height like a horse (1.0 blocks)
            if (stepHeightAttr != null && !stepHeightAttr.hasModifier(SPEED_MODIFIER_ID)) {
                stepHeightAttr.addTemporaryModifier(new EntityAttributeModifier(
                    SPEED_MODIFIER_ID,
                    0.4, // adds 0.4 to default 0.6 = 1.0 total
                    EntityAttributeModifier.Operation.ADD_VALUE
                ));
            }

            // Prevent fall damage
            player.fallDistance = 0;

        } else {
            // Remove modifiers if not wearing
            if (speedAttr != null) speedAttr.removeModifier(SPEED_MODIFIER_ID);
            if (stepHeightAttr != null) stepHeightAttr.removeModifier(SPEED_MODIFIER_ID);
        }
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}