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
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;

import java.util.List;

public class MeskarArmorItem extends Item {
    private final EquipmentType equipmentType;
    
    public MeskarArmorItem(Settings settings, EquipmentType equipmentType) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(toEquipmentSlot(equipmentType))
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE)
                .build()
        ));
        this.equipmentType = equipmentType;
    }
    
    /**
     * Convert EquipmentType to EquipmentSlot
     */
    private static EquipmentSlot toEquipmentSlot(EquipmentType type) {
        return switch (type) {
            case HELMET -> EquipmentSlot.HEAD;
            case CHESTPLATE -> EquipmentSlot.CHEST;
            case LEGGINGS -> EquipmentSlot.LEGS;
            case BOOTS -> EquipmentSlot.FEET;
            default -> EquipmentSlot.CHEST;
        };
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