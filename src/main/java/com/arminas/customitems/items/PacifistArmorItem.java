package com.arminas.customitems.items;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;

import java.util.List;

public class PacifistArmorItem extends Item {

    private final EquipmentSlot slot;

    public PacifistArmorItem(EquipmentSlot slot, Settings settings) {
        super(settings);  // Don't override the equippable component!
        this.slot = slot;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot equipmentSlot) {
        if (entity instanceof PlayerEntity player) {
            if (player.getEquippedStack(slot).getItem() == this) {
                List<MobEntity> nearbyMobs = world.getEntitiesByClass(
                    MobEntity.class,
                    Box.of(player.getPos(), 32, 32, 32),
                    mob -> mob.getTarget() == player
                );

                for (MobEntity mob : nearbyMobs) {
                    mob.setTarget(null);
                }
            }
        }
        super.inventoryTick(stack, world, entity, equipmentSlot);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }
}