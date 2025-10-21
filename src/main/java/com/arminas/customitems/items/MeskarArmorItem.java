package com.arminas.customitems.items;

import java.util.List;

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

/**
 * Meskar Armor - Dark/Wither themed combat armor
 * 
 * Full Set Bonus:
 * - Grants Strength I to the wearer
 * - Applies Weakness I to nearby players (10 block radius)
 */
public class MeskarArmorItem extends Item {
    private final EquipmentType equipmentType;
    
    public MeskarArmorItem(Settings settings, EquipmentType equipmentType) {
        super(settings);  // Don't override the equippable component!
        this.equipmentType = equipmentType;
    }


    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (!(entity instanceof PlayerEntity player)) {
            super.inventoryTick(stack, world, entity, slot);
            return;
        }
        
        // Check if wearing full set
        if (hasFullSet(player)) {
            // Give Strength I to the wearer
            player.addStatusEffect(new StatusEffectInstance(
                StatusEffects.STRENGTH,
                40, // 2 seconds worth of ticks (reapplied constantly)
                0,  // Amplifier 0 = Strength I
                false, // Don't show ambient particles
                false, // Don't show particles
                true   // Show icon
            ));
            
            // Apply Weakness to nearby players
            applyWeaknessToNearbyPlayers(player, world);
        }
        
        super.inventoryTick(stack, world, entity, slot);
    }

    /**
     * Checks if the player is wearing a full set of Meskar armor
     */
    private static boolean hasFullSet(PlayerEntity player) {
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
    private static void applyWeaknessToNearbyPlayers(PlayerEntity wearer, ServerWorld world) {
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
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}