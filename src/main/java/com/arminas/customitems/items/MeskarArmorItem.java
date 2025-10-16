package com.arminas.customitems.items;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;

public class MeskarArmorItem extends Item {
    private final EquipmentType equipmentType;
    
    public MeskarArmorItem(Settings settings, EquipmentType equipmentType) {
        super(settings);
        this.equipmentType = equipmentType;
    }

    /**
     * Checks if the player is wearing a full set of Meskar armor
     */
    public static boolean hasFullSet(PlayerEntity player) {
        ItemStack helmet = player.getEquippedStack(EquipmentSlot.HEAD);
        ItemStack chestplate = player.getEquippedStack(EquipmentSlot.CHEST);
        ItemStack leggings = player.getEquippedStack(EquipmentSlot.LEGS);
        ItemStack boots = player.getEquippedStack(EquipmentSlot.FEET);

        return helmet.getItem() instanceof MeskarArmorItem &&
               chestplate.getItem() instanceof MeskarArmorItem &&
               leggings.getItem() instanceof MeskarArmorItem &&
               boots.getItem() instanceof MeskarArmorItem;
    }

    /**
     * Applies Weakness I to all players within 10 blocks
     */
    public static void applyWeaknessToNearbyPlayers(PlayerEntity wearer, ServerWorld world) {
        Box area = new Box(
            wearer.getX() - 10, wearer.getY() - 10, wearer.getZ() - 10,
            wearer.getX() + 10, wearer.getY() + 10, wearer.getZ() + 10
        );

        List<PlayerEntity> nearbyPlayers = world.getEntitiesByClass(
            PlayerEntity.class, 
            area, 
            player -> player != wearer && !player.isSpectator()
        );

        for (PlayerEntity nearbyPlayer : nearbyPlayers) {
            nearbyPlayer.addStatusEffect(new StatusEffectInstance(
                StatusEffects.WEAKNESS,
                40, // 2 seconds worth of ticks (reapplied constantly)
                0,  // Amplifier 0 = Weakness I
                false, // Don't show ambient particles
                false, // Don't show particles
                true   // Show icon
            ));
        }
    }
}