package com.arminas.customitems.items;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

/**
 * Levitation Boots - Special boots that grant speed, increased step height, and no fall damage
 */
public class LevitationBootsItem extends Item {
    private static final Identifier SPEED_MODIFIER_ID = Identifier.of("customitems", "boots_speed");
    private static final Identifier STEP_HEIGHT_MODIFIER_ID = Identifier.of("customitems", "boots_step_height");

    public LevitationBootsItem(Settings settings) {
        super(settings);  // Settings already includes .armor() from registration
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (!(entity instanceof PlayerEntity player)) return;

        boolean wearing = player.getEquippedStack(EquipmentSlot.FEET).getItem() == this;
        EntityAttributeInstance speedAttr = player.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
        EntityAttributeInstance stepHeightAttr = player.getAttributeInstance(EntityAttributes.STEP_HEIGHT);

        if (wearing) {
            // Add speed boost
            if (speedAttr != null && !speedAttr.hasModifier(SPEED_MODIFIER_ID)) {
                speedAttr.addTemporaryModifier(new EntityAttributeModifier(
                    SPEED_MODIFIER_ID,
                    0.2,
                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                ));
            }

            // Add step height boost
            if (stepHeightAttr != null && !stepHeightAttr.hasModifier(STEP_HEIGHT_MODIFIER_ID)) {
                stepHeightAttr.addTemporaryModifier(new EntityAttributeModifier(
                    STEP_HEIGHT_MODIFIER_ID,
                    0.4,
                    EntityAttributeModifier.Operation.ADD_VALUE
                ));
            }

            // Remove fall damage
            player.fallDistance = 0;
        } else {
            // Remove modifiers when not wearing
            if (speedAttr != null) speedAttr.removeModifier(SPEED_MODIFIER_ID);
            if (stepHeightAttr != null) stepHeightAttr.removeModifier(STEP_HEIGHT_MODIFIER_ID);
        }
        
        super.inventoryTick(stack, world, entity, slot);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }
}