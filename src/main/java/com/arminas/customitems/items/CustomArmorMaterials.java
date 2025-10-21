package com.arminas.customitems.items;

import net.minecraft.item.Item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;

/**
 * Custom armor materials for the Custom Items mod.
 * 
 * MESKAR ARMOR: Grants Strength I to wearer and Weakness I to nearby players (10 block radius)
 * ELARION ARMOR: Doubles max health and grows crops in 20 block radius
 * NOX ARMOR: Grants Speed II and creative flight in survival mode
 * 
 * All armor sets have Netherite-level stats and are unbreakable.
 */
public class CustomArmorMaterials {
    
    // ========== MESKAR ARMOR ==========
    // Dark/Wither themed - Combat focused with debuff aura
    
    public static final int MESKAR_BASE_DURABILITY = 37; // Netherite level
    
    public static final RegistryKey<EquipmentAsset> MESKAR_ARMOR_KEY = 
        RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, 
            Identifier.of("customitems", "meskar")
        );
    
    public static final TagKey<Item> REPAIRS_MESKAR_ARMOR = 
        TagKey.of(
            Registries.ITEM.getKey(), 
            Identifier.of("customitems", "repairs_meskar_armor")
        );
    
    public static final ArmorMaterial MESKAR = new ArmorMaterial(
        MESKAR_BASE_DURABILITY,
        Map.of(
            EquipmentType.HELMET, 3,      // Netherite values
            EquipmentType.CHESTPLATE, 8,
            EquipmentType.LEGGINGS, 6,
            EquipmentType.BOOTS, 3
        ),
        15,  // Enchantability (Netherite = 15)
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
        3.0F,  // Toughness (Netherite = 3.0)
        0.1F,  // Knockback resistance (Netherite = 0.1)
        REPAIRS_MESKAR_ARMOR,
        MESKAR_ARMOR_KEY
    );
    
    // ========== ELARION ARMOR ==========
    // Nature/Life themed - Doubles HP and grows crops
    
    public static final int ELARION_BASE_DURABILITY = 37;
    
    public static final RegistryKey<EquipmentAsset> ELARION_ARMOR_KEY = 
        RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, 
            Identifier.of("customitems", "elarion")
        );
    
    public static final TagKey<Item> REPAIRS_ELARION_ARMOR = 
        TagKey.of(
            Registries.ITEM.getKey(), 
            Identifier.of("customitems", "repairs_elarion_armor")
        );
    
    public static final ArmorMaterial ELARION = new ArmorMaterial(
        ELARION_BASE_DURABILITY,
        Map.of(
            EquipmentType.HELMET, 3,
            EquipmentType.CHESTPLATE, 8,
            EquipmentType.LEGGINGS, 6,
            EquipmentType.BOOTS, 3
        ),
        15,
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
        3.0F,
        0.1F,
        REPAIRS_ELARION_ARMOR,
        ELARION_ARMOR_KEY
    );
    
    // ========== NOX ARMOR ==========
    // Shadow/Mobility themed - Speed and creative flight
    
    public static final int NOX_BASE_DURABILITY = 37;
    
    public static final RegistryKey<EquipmentAsset> NOX_ARMOR_KEY = 
        RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, 
            Identifier.of("customitems", "nox")
        );
    
    public static final TagKey<Item> REPAIRS_NOX_ARMOR = 
        TagKey.of(
            Registries.ITEM.getKey(), 
            Identifier.of("customitems", "repairs_nox_armor")
        );
    
    public static final ArmorMaterial NOX = new ArmorMaterial(
        NOX_BASE_DURABILITY,
        Map.of(
            EquipmentType.HELMET, 3,
            EquipmentType.CHESTPLATE, 8,
            EquipmentType.LEGGINGS, 6,
            EquipmentType.BOOTS, 3
        ),
        15,
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
        3.0F,
        0.1F,
        REPAIRS_NOX_ARMOR,
        NOX_ARMOR_KEY
    );
    
    // ========== PACIFIST ARMOR ==========
    // Peace themed - Mobs don't attack you (no full set required)
    
    public static final int PACIFIST_BASE_DURABILITY = 37;
    
    public static final RegistryKey<EquipmentAsset> PACIFIST_ARMOR_KEY = 
        RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, 
            Identifier.of("customitems", "pacifist")
        );
    
    public static final TagKey<Item> REPAIRS_PACIFIST_ARMOR = 
        TagKey.of(
            Registries.ITEM.getKey(), 
            Identifier.of("customitems", "repairs_pacifist_armor")
        );
    
    public static final ArmorMaterial PACIFIST = new ArmorMaterial(
        PACIFIST_BASE_DURABILITY,
        Map.of(
            EquipmentType.HELMET, 3,
            EquipmentType.CHESTPLATE, 8,
            EquipmentType.LEGGINGS, 6,
            EquipmentType.BOOTS, 3
        ),
        15,
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
        3.0F,
        0.1F,
        REPAIRS_PACIFIST_ARMOR,
        PACIFIST_ARMOR_KEY
    );
    
    // ========== SINGLE PIECE ITEMS (For special helmets/boots) ==========
    // Each needs its own material to properly reference its textures
    // UPGRADED TO NETHERITE LEVEL STATS
    
    public static final int SPECIAL_ITEM_DURABILITY = 37; // Changed from 33 (Diamond) to 37 (Netherite)
    
    public static final RegistryKey<EquipmentAsset> RAIN_CROWN_KEY = 
        RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, 
            Identifier.of("customitems", "rain_curse_helmet")
        );
    
    public static final RegistryKey<EquipmentAsset> NIGHT_VISION_CROWN_KEY = 
        RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, 
            Identifier.of("customitems", "night_vision_crown")
        );
    
    public static final RegistryKey<EquipmentAsset> LEVITATION_BOOTS_KEY = 
        RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, 
            Identifier.of("customitems", "levitation_boots")
        );
    
    public static final TagKey<Item> REPAIRS_SPECIAL_ITEMS = 
        TagKey.of(
            Registries.ITEM.getKey(), 
            Identifier.of("customitems", "repairs_special_items")
        );
    
    // Rain Crown Material - NETHERITE STATS
    public static final ArmorMaterial RAIN_CROWN = new ArmorMaterial(
        SPECIAL_ITEM_DURABILITY,
        Map.of(EquipmentType.HELMET, 3),
        15,
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,  // Changed from IRON
        3.0F,  // Changed from 2.0F (Diamond) to 3.0F (Netherite)
        0.1F,  // Changed from 0.0F to 0.1F (Netherite knockback resistance)
        REPAIRS_SPECIAL_ITEMS,
        RAIN_CROWN_KEY
    );
    
    // Night Vision Crown Material - NETHERITE STATS
    public static final ArmorMaterial NIGHT_VISION_CROWN = new ArmorMaterial(
        SPECIAL_ITEM_DURABILITY,
        Map.of(EquipmentType.HELMET, 3),
        15,
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,  // Changed from GOLD
        3.0F,  // Changed from 2.0F (Diamond) to 3.0F (Netherite)
        0.1F,  // Changed from 0.0F to 0.1F (Netherite knockback resistance)
        REPAIRS_SPECIAL_ITEMS,
        NIGHT_VISION_CROWN_KEY
    );
    
    // Levitation Boots Material - NETHERITE STATS
    public static final ArmorMaterial LEVITATION_BOOTS = new ArmorMaterial(
        SPECIAL_ITEM_DURABILITY,
        Map.of(EquipmentType.BOOTS, 3),
        15,
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,  // Changed from DIAMOND
        3.0F,  // Changed from 2.0F (Diamond) to 3.0F (Netherite)
        0.1F,  // Changed from 0.0F to 0.1F (Netherite knockback resistance)
        REPAIRS_SPECIAL_ITEMS,
        LEVITATION_BOOTS_KEY
    );
}