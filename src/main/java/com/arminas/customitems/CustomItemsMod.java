package com.arminas.customitems;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.text.Text;
import com.arminas.customitems.blocks.MegaTorchBlock;
import com.arminas.customitems.items.BedrockPickaxeItem;
import com.arminas.customitems.items.CreeperRepellentItem;
import com.arminas.customitems.items.CustomArmorMaterials;
import com.arminas.customitems.items.ElarionArmorItem;
import com.arminas.customitems.items.EnchantedClockItem;
import com.arminas.customitems.items.ExcavatorItem;
import com.arminas.customitems.items.GuiditeArmorMaterial;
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
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import com.arminas.customitems.network.StopJukeboxSoundPayload;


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

    // Guidite Set (NEW - Following Fabric Tutorial)
    public static Item GUIDITE_HELMET;
    public static Item GUIDITE_CHESTPLATE;
    public static Item GUIDITE_LEGGINGS;
    public static Item GUIDITE_BOOTS;

    @Override
    public void onInitialize() {
     
     
   // NEW (CORRECT):
Registry.register(
    Registries.SOUND_EVENT,
    Identifier.of("customitems", "music_disc.love"),
    MusicDiscOfLoveItem.MUSIC_DISC_LOVE_SOUND
);
        
        // Register the packet
        StopJukeboxSoundPayload.register();
        




        // ========== GUIDITE ARMOR SET (Following Fabric Tutorial) ==========
        GUIDITE_HELMET = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "guidite_helmet"),
            new Item(new Item.Settings()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "guidite_helmet")))
                .armor(GuiditeArmorMaterial.INSTANCE, EquipmentType.HELMET)
                .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE))
        );

        GUIDITE_CHESTPLATE = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "guidite_chestplate"),
            new Item(new Item.Settings()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "guidite_chestplate")))
                .armor(GuiditeArmorMaterial.INSTANCE, EquipmentType.CHESTPLATE)
                .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE))
        );

        GUIDITE_LEGGINGS = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "guidite_leggings"),
            new Item(new Item.Settings()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "guidite_leggings")))
                .armor(GuiditeArmorMaterial.INSTANCE, EquipmentType.LEGGINGS)
                .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE))
        );

        GUIDITE_BOOTS = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "guidite_boots"),
            new Item(new Item.Settings()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "guidite_boots")))
                .armor(GuiditeArmorMaterial.INSTANCE, EquipmentType.BOOTS)
                .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE))
        );


        // ========== MESKAR ARMOR SET ==========
// Set bonus: Strength I to wearer + Weakness I aura to nearby players
MESKAR_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_helmet"),
    new MeskarArmorItem(
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_helmet")))
            .armor(CustomArmorMaterials.MESKAR, EquipmentType.HELMET)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            ))),
        EquipmentType.HELMET
    )
);
MESKAR_CHESTPLATE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_chestplate"),
    new MeskarArmorItem(
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_chestplate")))
            .armor(CustomArmorMaterials.MESKAR, EquipmentType.CHESTPLATE)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            ))),
        EquipmentType.CHESTPLATE
    )
);
MESKAR_LEGGINGS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_leggings"),
    new MeskarArmorItem(
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_leggings")))
            .armor(CustomArmorMaterials.MESKAR, EquipmentType.LEGGINGS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            ))),
        EquipmentType.LEGGINGS
    )
);

MESKAR_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "meskar_boots"),
    new MeskarArmorItem(
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "meskar_boots")))
            .armor(CustomArmorMaterials.MESKAR, EquipmentType.BOOTS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            ))),
        EquipmentType.BOOTS
    )
);

// ========== ELARION ARMOR SET ==========
// Set bonus: Double max health + grows crops in 20 block radius
ELARION_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_helmet"),
    new ElarionArmorItem(
        EquipmentSlot.HEAD,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_helmet")))
            .armor(CustomArmorMaterials.ELARION, EquipmentType.HELMET)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

ELARION_CHESTPLATE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_chestplate"),
    new ElarionArmorItem(
        EquipmentSlot.CHEST,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_chestplate")))
            .armor(CustomArmorMaterials.ELARION, EquipmentType.CHESTPLATE)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

ELARION_LEGGINGS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_leggings"),
    new ElarionArmorItem(
        EquipmentSlot.LEGS,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_leggings")))
            .armor(CustomArmorMaterials.ELARION, EquipmentType.LEGGINGS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

ELARION_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "elarion_boots"),
    new ElarionArmorItem(
        EquipmentSlot.FEET,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "elarion_boots")))
            .armor(CustomArmorMaterials.ELARION, EquipmentType.BOOTS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

// ========== NOX ARMOR SET ==========
// Set bonus: Speed II + creative flight in survival mode
NOX_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_helmet"),
    new NoxArmorItem(
        EquipmentSlot.HEAD,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_helmet")))
            .armor(CustomArmorMaterials.NOX, EquipmentType.HELMET)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

NOX_CHESTPLATE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_chestplate"),
    new NoxArmorItem(
        EquipmentSlot.CHEST,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_chestplate")))
            .armor(CustomArmorMaterials.NOX, EquipmentType.CHESTPLATE)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

NOX_LEGGINGS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_leggings"),
    new NoxArmorItem(
        EquipmentSlot.LEGS,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_leggings")))
            .armor(CustomArmorMaterials.NOX, EquipmentType.LEGGINGS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

NOX_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "nox_boots"),
    new NoxArmorItem(
        EquipmentSlot.FEET,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "nox_boots")))
            .armor(CustomArmorMaterials.NOX, EquipmentType.BOOTS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Divine protection bestowed upon").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("the gods' chosen champions.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

// ========== PACIFIST ARMOR SET ==========
// Each piece makes mobs ignore you (no full set required)
PACIFIST_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "pacifist_helmet"),
    new PacifistArmorItem(
        EquipmentSlot.HEAD,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_helmet")))
            .armor(CustomArmorMaterials.PACIFIST, EquipmentType.HELMET)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Forged in a forgotten age.").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("All creatures instinctively turn away.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

PACIFIST_CHESTPLATE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "pacifist_chestplate"),
    new PacifistArmorItem(
        EquipmentSlot.CHEST,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_chestplate")))
            .armor(CustomArmorMaterials.PACIFIST, EquipmentType.CHESTPLATE)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Forged in a forgotten age.").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("All creatures instinctively turn away.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

PACIFIST_LEGGINGS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "pacifist_leggings"),
    new PacifistArmorItem(
        EquipmentSlot.LEGS,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_leggings")))
            .armor(CustomArmorMaterials.PACIFIST, EquipmentType.LEGGINGS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Forged in a forgotten age.").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("All creatures instinctively turn away.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

PACIFIST_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "pacifist_boots"),
    new PacifistArmorItem(
        EquipmentSlot.FEET,
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "pacifist_boots")))
            .armor(CustomArmorMaterials.PACIFIST, EquipmentType.BOOTS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Forged in a forgotten age.").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("All creatures instinctively turn away.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);
        // Register Enchanted Clock
        ENCHANTED_CLOCK = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "enchanted_clock"),
    new EnchantedClockItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Salvaged from a world in collapse.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("Its power defies the natural order.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "enchanted_clock"))))
);
        // Register Bedrock Pickaxe
  // Register Bedrock Pickaxe
BEDROCK_PICKAXE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "bedrock_pickaxe"),
    new BedrockPickaxeItem(new Item.Settings()
        .maxDamage(3)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Forged by desperate hands to breach the impossible.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("Its edge dulled by layers of the unbreakable.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "bedrock_pickaxe"))))
);

        // Register Music Disc of Love
     MUSIC_DISC_OF_LOVE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "music_disc_of_love"),
    new MusicDiscOfLoveItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("\"TIFU / My (20F) girlfriend of two years told me the music that I (25M)").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("play during sex is weird and a major turn off\"").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("TIFU: A little back story; when I first started having sex I researched").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("into ways to be better as I was a little stiff and pretty much had no idea").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("what I was doing. I read online that you can play music and match the").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("rhythm in order to put on a better performance.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I searched love making songs and started slowly creating a playlist in which").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("I was comfortable matching the rhythm.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("There are a few songs to my playlist. However there is one song in particular,").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("which actually happens to be my favourite, that my girlfriend hates and says").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("turns her off in a major way.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I don't understand why it has taken her two years to tell me she hates that").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("song, it's a good love making song with good rhythm. I feel the way I fucked").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("up is I could have possibly asked her previously if she likes the playlist or").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("any songs she'd like to add/change. But to leave it for two years thinking").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("our sex life is great but in her eyes has just been ruined by my music has").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("left the whole situation feeling awkward and I'm a bit annoyed.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I pretty much played this tune every single time so the amount of times she").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("must have not been enjoying it, when I thought the complete opposite is").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("annoying but also embarrassing in ways.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("Not to mention my previous partners, however they never complained about").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("the song so maybe it's just her?").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("It's fucked up the relationship tbh because sex feels awkward now. The other").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("day we were having sex with no music but I was still thrusting to the tune").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("playing in my head. She recognised this and asked me to stop.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I thought this song was perfect and I always thrust along with the tune and").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("feel it gives me the perfect rhythm for doing the deed to. I usually bust to").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("this song and find it devastating she hates the song.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("TL;DR She hates my love making tunes and didn't tell me for over two years").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("making sex now awkward.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("UPDATE: TIFU - Posting on Reddit about our sex life with CBAT and now our").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("relationship has ended").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("Ok this exploded more than I expected, and has been a bit overwhelming with").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("the messages but thought I'd give an update.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("The attention hasn't been exactly positive and this hasn't been the best thing").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("to happen for my relationship and it's now sadly ended.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I didn't expect it to blow up so much, I should of used an anonymous name").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("instead of my real name and our real ages.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("There aren't many 25 year old Tyler Life's who are in a relationship with their").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("s/o for 2 years who is 20.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("Unfortunately her younger sister recognised this and showed her parents who").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("wasn't happy at all and made the situation extremely awkward.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("What made it more awkward, and cemented the fact that it was me, is that they").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("recognised the song. Once at a family dinner we were discussing music tastes").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("and my ex girlfriend stated that I have an odd taste in music. Everyone laughed").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("and pressed me to play something from my phone of what I like as music, to").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("which I then blessed their ears with CBAT.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("Her father laughed and said it was terrible, I guess we all have different tastes.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("Although I nodded in agreement at the time, I was thinking in my head that").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("this is a great fucking song.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("We are over now and I am moving on. I already revealed my face on tiktok,").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("but with the amount of hate I originally got I decided to say I didn't have it").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("and backtracked.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I don't think the song is that bad and I had no idea she didn't like it until").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("recently and as soon as I did I stopped. I didn't force her CBAT, not all can").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("handle CBAT, I know it's different.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I know a lot have asked for face reveal and playlist. My playlist I actually").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("burned onto a CD and have been using my CD player. But I'll go on YouTube").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("and try link all the songs in one playlist and share.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("I'll also leave my tiktok and playlist in my bio now, most you probably seen").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("me before I backtracked from the hate.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal(""),
            Text.literal("TL;DR Made Reddit post and finished our relationship").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "music_disc_of_love"))))
);

        // Register Void Hole Item
        VOID_HOLE_ITEM = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "void_hole"),
            new VoidHoleItem(new Item.Settings()
                .maxCount(1)
                .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                    Text.literal(""),
                    Text.literal("Right-click to delete items").formatted(Formatting.DARK_RED),
                    Text.literal("Items are gone forever!").formatted(Formatting.RED, Formatting.BOLD),
                    Text.literal(""),
                    Text.literal("\"The abyss consumes all.\"").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC)
                )))
                .useItemPrefixedTranslationKey()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "void_hole"))))
        );

        // Register Excavator
        EXCAVATOR = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "excavator"),
    new ExcavatorItem(new Item.Settings()
        .maxDamage(3000)
        .component(DataComponentTypes.ATTRIBUTE_MODIFIERS, ExcavatorItem.createAttributeModifiers())
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("'PickovelPickovelPickovelPickovelPickovelPickovel").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("PickovelPickovelPickovelPickovelPickovelPickovel").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("PickovelPickovelPickovelPickovelPickovelPickovel'").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "excavator"))))
);

        // Register Infinite Lava Bucket
        INFINITE_LAVA_BUCKET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "infinite_lava_bucket"),
    new InfiniteBucketItem(Fluids.LAVA, new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("The bottom fell away long ago, replaced by a window to liquid fire.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "infinite_lava_bucket"))))
);

        // Register Infinite Water Bucket
        INFINITE_WATER_BUCKET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "infinite_water_bucket"),
    new InfiniteBucketItem(Fluids.WATER, new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Connected to every river, every spring, every drop of rain that will ever fall.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "infinite_water_bucket"))))
);

        // Register Magic Mirror
       MAGIC_MIRROR = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "magic_mirror"),
    new MagicMirrorItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("It shows you home, wherever that may be.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "magic_mirror"))))
);
        // Register Immovable Enchantment
     IMMOVABLE_ENCHANTMENT = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "immovable_enchantment"),
    new ImmovableEnchantmentItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Their final command: You will not move. You will not flee.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "immovable_enchantment"))))
);

      // Register Player Leash
PLAYER_LEASH = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "player_leash"),
    new PlayerLeashItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Forged to bind even the divine.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "player_leash"))))
);

        // Register Levitation Boots
        // Levitation Boots (Boots that give speed, step height, and no fall damage)
// Register Levitation Boots
// Levitation Boots (Boots that give speed, step height, and no fall damage)
LEVITATION_BOOTS = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "levitation_boots"),
    new LevitationBootsItem(
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "levitation_boots")))
            .armor(CustomArmorMaterials.LEVITATION_BOOTS, EquipmentType.BOOTS)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("A gift born from divine whimsy and perhaps too much wine.").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("Elarion found it hilarious.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);
NIGHT_VISION_CROWN = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "night_vision_crown"),
    new NightVisionCrownItem(
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "night_vision_crown")))
            .armor(CustomArmorMaterials.NIGHT_VISION_CROWN, EquipmentType.HELMET)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Its gaze pierces even the quietest shadows.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

INVISIBILITY_CLOAK = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "invisibility_cloak"),
    new InvisibilityCloakItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("An ancient garment of forgotten origin.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("The night embraces its wearer as one of its own.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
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
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Payment for safe passage across the final threshold.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("The totem endures... for a time.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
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
        .noCollision()  // ADD THIS LINE - allows walking through like a torch
        .registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(MOD_ID, "mega_torch"))))
);

       MEGA_TORCH = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "mega_torch"),
    new BlockItem(MEGA_TORCH_BLOCK, new Item.Settings()
        .maxCount(8)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Some fires are meant to burn forever. This is one of them.").styled(s -> s.withColor(0x800080).withItalic(true)),
            Text.literal("The world around you seems brighter...").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "mega_torch"))))
);
        // Register Long Reach Axe
     LONG_REACH_AXE = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "long_reach_axe"),
    new LongReachAxeItem(new Item.Settings()
        .maxDamage(3000)
        .attributeModifiers(LongReachAxeItem.createAttributeModifiers())
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("From the depths came a tool to conquer the canopy.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "long_reach_axe"))))
);

        // Register Lightning Striker
        LIGHTNING_STRIKER = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "lightning_striker"),
    new LightningStrikerItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("It hungers for the nearest soul. Distance means nothing to divine wrath.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "lightning_striker"))))
);
  RAIN_CURSE_HELMET = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "rain_curse_helmet"),
    new RainCurseHelmetItem(
        new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "rain_curse_helmet")))
            .armor(CustomArmorMaterials.RAIN_CROWN, EquipmentType.HELMET)
            .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                Text.literal("Three gods shaped this crown, each with different intent.").styled(s -> s.withColor(0x800080).withItalic(true)),
                Text.literal("One bound it. One blessed it. One kept it from destroying the world.").styled(s -> s.withColor(0x800080).withItalic(true))
            )))
    )
);

        // Register Creeper Repellent
      CREEPER_REPELLENT = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "creeper_repellent"),
    new CreeperRepellentItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Belief alone shouldn't be enough. And yet, here we are.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
        .useItemPrefixedTranslationKey()
        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "creeper_repellent"))))
);

        // Register Player Size Changer
       PLAYER_SIZE_CHANGER = Registry.register(
    Registries.ITEM,
    Identifier.of(MOD_ID, "player_size_changer"),
    new PlayerSizeChangerItem(new Item.Settings()
        .maxCount(1)
        .component(DataComponentTypes.LORE, new LoreComponent(List.of(
            Text.literal("Created apart for good reason. Combined despite it.").styled(s -> s.withColor(0x800080).withItalic(true))
        )))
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

            // Add Guidite armor to creative inventory
            content.add(GUIDITE_HELMET);
            content.add(GUIDITE_CHESTPLATE);
            content.add(GUIDITE_LEGGINGS);
            content.add(GUIDITE_BOOTS);
        });

        LOGGER.info("Custom Items Mod Loaded with 41 custom items!");
    }
}