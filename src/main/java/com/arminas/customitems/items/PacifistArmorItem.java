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

public class PacifistArmorItem extends Item {

    private final EquipmentSlot slot;

    public PacifistArmorItem(EquipmentSlot slot, Settings settings) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(slot)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_IRON)
                .build()
        ));
        this.slot = slot;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot equipmentSlot) {
        if (entity instanceof PlayerEntity player) {
            if (player.getEquippedStack(slot).getItem() == this) {
                // Find all hostile mobs within 16 blocks
                List<MobEntity> nearbyMobs = world.getEntitiesByClass(
                    MobEntity.class,
                    Box.of(player.getPos(), 32, 32, 32),
                    mob -> mob.getTarget() == player
                );

                // Make them forget about the player
                for (MobEntity mob : nearbyMobs) {
                    mob.setTarget(null);
                }
            }
        }
        super.inventoryTick(stack, world, entity, equipmentSlot);
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}