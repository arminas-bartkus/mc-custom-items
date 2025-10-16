package com.arminas.customitems;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.arminas.customitems.blocks.MegaTorchBlock;
import com.arminas.customitems.items.BedrockPickaxeItem;
import com.arminas.customitems.items.CreeperRepellentItem;
import com.arminas.customitems.items.ElarionArmorItem;
import com.arminas.customitems.items.EnchantedClockItem;
import com.arminas.customitems.items.ExcavatorItem;
import com.arminas.customitems.items.ImmovableEnchantmentItem;
import com.arminas.customitems.items.InfiniteBucketItem;
import com.arminas.customitems.items.InvisibilityCloakItem;
import com.arminas.customitems.items.KeepInventoryTotemItem;
import com.arminas.customitems.items.LevitationBootsItem;
import com.arminas.customitems.items.LightningStrikerItem;
import com.arminas.customitems.items.LongReachAxeItem;
import com.arminas.customitems.items.MagicMirrorItem;
import com.arminas.customitems.items.MeskarArmorItem;
import com.arminas.customitems.items.MusicDiscOfLoveItem;
import com.arminas.customitems.items.NightVisionCrownItem;
import com.arminas.customitems.items.NoxArmorItem;
import com.arminas.customitems.items.PacifistArmorItem;
import com.arminas.customitems.items.PlayerLeashItem;
import com.arminas.customitems.items.PlayerSizeChangerItem;
import com.arminas.customitems.items.RainCurseHelmetItem;
import com.arminas.customitems.items.VoidHoleItem;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
// Add to imports:
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.List;


public class CustomItemsMod implements ModInitializer {
    public static final String MOD_ID = "customitems";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Declare all items
    public static Item ENCHANTED_CLOCK;
    public static Item BEDROCK_PICKAXE;
    public static Item MUSIC_DISC_OF_LOVE;
    public static Item VOID_HOLE_ITEM;
    public static Item EXCAVATOR;
    public static Item INFINITE_LAVA_BUCKET;
    public static Item INFINITE_WATER_BUCKET;
    public static Item MAGIC_MIRROR;
    public static Item IMMOVABLE_ENCHANTMENT;
    public static Item PLAYER_LEASH;
    public static Item LEVITATION_BOOTS;
    public static Item NIGHT_VISION_CROWN;
    public static Item PACIFIST_HELMET;
    public static Item PACIFIST_CHESTPLATE;
    public static Item PACIFIST_LEGGINGS;
    public static Item PACIFIST_BOOTS;
    public static Item INVISIBILITY_CLOAK;
    public static Item KEEP_INVENTORY_TOTEM;
    public static Item MEGA_TORCH;
    public static Item LONG_REACH_AXE;
    public static Item LIGHTNING_STRIKER;
    public static Item RAIN_CURSE_HELMET;
    public static Item CREEPER_REPELLENT;
    public static Item PLAYER_SIZE_CHANGER;
    public static Block MEGA_TORCH_BLOCK;

        // Meskar Set
    public static Item MESKAR_HELMET;
    public static Item MESKAR_CHESTPLATE;
    public static Item MESKAR_LEGGINGS;
    public static Item MESKAR_BOOTS;

    // Nox Set
    public static Item NOX_HELMET;
    public static Item NOX_CHESTPLATE;
    public static Item NOX_LEGGINGS;
    public static Item NOX_BOOTS;

    // Elarion Set
    public static Item ELARION_HELMET;
    public static Item ELARION_CHESTPLATE;
    public static Item ELARION_LEGGINGS;
    public static Item ELARION_BOOTS;

    @Override
    public void onInitialize() {
        LOGGER.info("Custom Items Mod Loading!");
        


// Register Meskar Armor pieces with lore
MESKAR_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_helmet"),
    new MeskarArmorItem(EquipmentSlot.HEAD, new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal(""),
            Text.literal("Set Bonus:").formatted(Formatting.GOLD, Formatting.BOLD),
            Text.literal("  ▪ Wearer: ").formatted(Formatting.GRAY)
                .append(Text.literal("Strength I").formatted(Formatting.RED)),
            Text.literal("  ▪ Nearby Players: ").formatted(Formatting.GRAY)
                .append(Text.literal("Weakness I").formatted(Formatting.DARK_GRAY)),
            Text.literal(""),
            Text.literal("\"Forged in the fires of Mount Doom,").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("this armor drains the strength").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("of those who dare stand near.\"").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC)
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_helmet"))))
);

MESKAR_CHESTPLATE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_chestplate"),
    new MeskarArmorItem(EquipmentSlot.CHEST, new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal(""),
            Text.literal("Set Bonus:").formatted(Formatting.GOLD, Formatting.BOLD),
            Text.literal("  ▪ Wearer: ").formatted(Formatting.GRAY)
                .append(Text.literal("Strength I").formatted(Formatting.RED)),
            Text.literal("  ▪ Nearby Players: ").formatted(Formatting.GRAY)
                .append(Text.literal("Weakness I").formatted(Formatting.DARK_GRAY)),
            Text.literal(""),
            Text.literal("\"Forged in the fires of Mount Doom,").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("this armor drains the strength").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("of those who dare stand near.\"").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC)
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_chestplate"))))
);

MESKAR_LEGGINGS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_leggings"),
    new MeskarArmorItem(EquipmentSlot.LEGS, new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal(""),
            Text.literal("Set Bonus:").formatted(Formatting.GOLD, Formatting.BOLD),
            Text.literal("  ▪ Wearer: ").formatted(Formatting.GRAY)
                .append(Text.literal("Strength I").formatted(Formatting.RED)),
            Text.literal("  ▪ Nearby Players: ").formatted(Formatting.GRAY)
                .append(Text.literal("Weakness I").formatted(Formatting.DARK_GRAY)),
            Text.literal(""),
            Text.literal("\"Forged in the fires of Mount Doom,").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("this armor drains the strength").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("of those who dare stand near.\"").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC)
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_leggings"))))
);

MESKAR_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_boots"),
    new MeskarArmorItem(EquipmentSlot.FEET, new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal(""),
            Text.literal("Set Bonus:").formatted(Formatting.GOLD, Formatting.BOLD),
            Text.literal("  ▪ Wearer: ").formatted(Formatting.GRAY)
                .append(Text.literal("Strength I").formatted(Formatting.RED)),
            Text.literal("  ▪ Nearby Players: ").formatted(Formatting.GRAY)
                .append(Text.literal("Weakness I").formatted(Formatting.DARK_GRAY)),
            Text.literal(""),
            Text.literal("\"Forged in the fires of Mount Doom,").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("this armor drains the strength").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
            Text.literal("of those who dare stand near.\"").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC)
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_boots"))))
);

// Register Nox Armor Set
NOX_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_helmet"),
    new NoxArmorItem(EquipmentSlot.HEAD, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_helmet"))))
);

NOX_CHESTPLATE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_chestplate"),
    new NoxArmorItem(EquipmentSlot.CHEST, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_chestplate"))))
);

NOX_LEGGINGS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_leggings"),
    new NoxArmorItem(EquipmentSlot.LEGS, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_leggings"))))
);

NOX_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_boots"),
    new NoxArmorItem(EquipmentSlot.FEET, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_boots"))))
);

// Register Elarion Armor Set
ELARION_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_helmet"),
    new ElarionArmorItem(EquipmentSlot.HEAD, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_helmet"))))
);

ELARION_CHESTPLATE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_chestplate"),
    new ElarionArmorItem(EquipmentSlot.CHEST, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_chestplate"))))
);

ELARION_LEGGINGS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_leggings"),
    new ElarionArmorItem(EquipmentSlot.LEGS, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_leggings"))))
);

ELARION_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_boots"),
    new ElarionArmorItem(EquipmentSlot.FEET, new Item.Settings()
        .maxDamage(500)
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_boots"))))
);



        // Register Enchanted Clock
        ENCHANTED_CLOCK = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "enchanted_clock"),
            new EnchantedClockItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "enchanted_clock"))))
        );
        
        // Register Bedrock Pickaxe
        BEDROCK_PICKAXE = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "bedrock_pickaxe"),
            new BedrockPickaxeItem(new Item.Settings()
                .maxDamage(3)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "bedrock_pickaxe"))))
        );
        
        // Register Music Disc of Love
        MUSIC_DISC_OF_LOVE = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "music_disc_of_love"),
            new MusicDiscOfLoveItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "music_disc_of_love"))))
        );
        
        // Register Void Hole Item
        VOID_HOLE_ITEM = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "void_hole"),
            new VoidHoleItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "void_hole"))))
        );
        
      // Register Excavator
// Register Excavator
EXCAVATOR = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "excavator"),
    new ExcavatorItem(new Item.Settings()
        .maxDamage(500)
        .component(DataComponentTypes.ATTRIBUTE_MODIFIERS, ExcavatorItem.createAttributeModifiers())
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "excavator"))))
);
        
        // Register Infinite Lava Bucket
        INFINITE_LAVA_BUCKET = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "infinite_lava_bucket"),
            new InfiniteBucketItem(Fluids.LAVA, new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "infinite_lava_bucket"))))
        );
        
        // Register Infinite Water Bucket
        INFINITE_WATER_BUCKET = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "infinite_water_bucket"),
            new InfiniteBucketItem(Fluids.WATER, new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "infinite_water_bucket"))))
        );
        
        // Register Magic Mirror
        MAGIC_MIRROR = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "magic_mirror"),
            new MagicMirrorItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "magic_mirror"))))
        );
        
        // Register Immovable Enchantment
        IMMOVABLE_ENCHANTMENT = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "immovable_enchantment"),
            new ImmovableEnchantmentItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "immovable_enchantment"))))
        );
        
        // Register Player Leash
        PLAYER_LEASH = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "player_leash"),
            new PlayerLeashItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "player_leash"))))
        );
        
        // Register Levitation Boots
        LEVITATION_BOOTS = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "levitation_boots"),
            new LevitationBootsItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "levitation_boots"))))
        );
        
        // Register Night Vision Crown
        NIGHT_VISION_CROWN = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "night_vision_crown"),
            new NightVisionCrownItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "night_vision_crown"))))
        );
        
        // Register Pacifist Armor Set
        PACIFIST_HELMET = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "pacifist_helmet"),
            new PacifistArmorItem(EquipmentSlot.HEAD, new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_helmet"))))
        );
        
        PACIFIST_CHESTPLATE = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "pacifist_chestplate"),
            new PacifistArmorItem(EquipmentSlot.CHEST, new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_chestplate"))))
        );
        
        PACIFIST_LEGGINGS = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "pacifist_leggings"),
            new PacifistArmorItem(EquipmentSlot.LEGS, new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_leggings"))))
        );
        
        PACIFIST_BOOTS = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "pacifist_boots"),
            new PacifistArmorItem(EquipmentSlot.FEET, new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_boots"))))
        );
        
        // Register Invisibility Cloak
        INVISIBILITY_CLOAK = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "invisibility_cloak"),
            new InvisibilityCloakItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "invisibility_cloak"))))
        );
        
        // Register Keep Inventory Totem
        KEEP_INVENTORY_TOTEM = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "keep_inventory_totem"),
            new KeepInventoryTotemItem(new Item.Settings()
                .maxCount(1)
                .maxDamage(5)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "keep_inventory_totem"))))
        );
        
        // Register Mega Torch Block and Item
        MEGA_TORCH_BLOCK = Registry.register(
            Registries.BLOCK,
            Identifier.of(MOD_ID, "mega_torch"),
            new MegaTorchBlock(AbstractBlock.Settings.create()
                .mapColor(MapColor.LIGHT_GRAY)
                .strength(0.0f)
                .sounds(BlockSoundGroup.WOOD)
                .luminance(state -> 15)
                .nonOpaque()
                .registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(MOD_ID, "mega_torch"))))
        );
        
        MEGA_TORCH = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "mega_torch"),
            new BlockItem(MEGA_TORCH_BLOCK, new Item.Settings()
                .maxCount(64)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "mega_torch"))))
        );
        
        // Register Long Reach Axe
        LONG_REACH_AXE = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "long_reach_axe"),
            new LongReachAxeItem(new Item.Settings()
                .maxDamage(500)
                .attributeModifiers(LongReachAxeItem.createAttributeModifiers())
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "long_reach_axe"))))
        );
        
        // Register Lightning Striker
        LIGHTNING_STRIKER = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "lightning_striker"),
            new LightningStrikerItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "lightning_striker"))))
        );
        
        // Register Rain Curse Helmet
        RAIN_CURSE_HELMET = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "rain_curse_helmet"),
            new RainCurseHelmetItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "rain_curse_helmet"))))
        );
        
        // Register Creeper Repellent
        CREEPER_REPELLENT = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "creeper_repellent"),
            new CreeperRepellentItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "creeper_repellent"))))
        );
        
        // Register Player Size Changer
        PLAYER_SIZE_CHANGER = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "player_size_changer"),
            new PlayerSizeChangerItem(new Item.Settings()
                .maxCount(1)
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "player_size_changer"))))
        );

        // Register the leash tick handler
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                PlayerLeashItem.tickLeashes(player);
            }
        });
        
        // Add all items to creative inventory
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(content -> {
            content.add(ENCHANTED_CLOCK);
            content.add(BEDROCK_PICKAXE);
            content.add(MUSIC_DISC_OF_LOVE);
            content.add(VOID_HOLE_ITEM);
            content.add(EXCAVATOR);
            content.add(INFINITE_LAVA_BUCKET);
            content.add(INFINITE_WATER_BUCKET);
            content.add(MAGIC_MIRROR);
            content.add(IMMOVABLE_ENCHANTMENT);
            content.add(PLAYER_LEASH);
            content.add(LEVITATION_BOOTS);
            content.add(NIGHT_VISION_CROWN);
            content.add(PACIFIST_HELMET);
            content.add(PACIFIST_CHESTPLATE);
            content.add(PACIFIST_LEGGINGS);
            content.add(PACIFIST_BOOTS);
            content.add(INVISIBILITY_CLOAK);
            content.add(KEEP_INVENTORY_TOTEM);
            content.add(MEGA_TORCH);
            content.add(LONG_REACH_AXE);
            content.add(LIGHTNING_STRIKER);
            content.add(RAIN_CURSE_HELMET);
            content.add(CREEPER_REPELLENT);
            content.add(PLAYER_SIZE_CHANGER);

            content.add(MESKAR_HELMET);
            content.add(MESKAR_CHESTPLATE);
            content.add(MESKAR_LEGGINGS);
            content.add(MESKAR_BOOTS);

            content.add(NOX_HELMET);
            content.add(NOX_CHESTPLATE);
            content.add(NOX_LEGGINGS);
            content.add(NOX_BOOTS);

            content.add(ELARION_HELMET);
            content.add(ELARION_CHESTPLATE);
            content.add(ELARION_LEGGINGS);
            content.add(ELARION_BOOTS);
        });
        
        LOGGER.info("Custom Items Mod Loaded with 25 custom items!");
    }
    

}