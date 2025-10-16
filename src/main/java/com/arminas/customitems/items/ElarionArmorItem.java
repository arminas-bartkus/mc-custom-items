package com.arminas.customitems.items;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class ElarionArmorItem extends Item {
    private final EquipmentSlot slot;
    private static final Identifier HEALTH_MODIFIER_ID = Identifier.of("customitems", "elarion_health");
    
    public ElarionArmorItem(EquipmentSlot slot, Settings settings) {
        super(settings.component(
            DataComponentTypes.EQUIPPABLE,
            EquippableComponent.builder(slot)
                .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE)
                .build()
        ));
        this.slot = slot;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        if (!(entity instanceof PlayerEntity player)) return;
        
        boolean wearingFullSet = isWearingFullSet(player);
        
        // Handle double HP
        var healthAttr = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);
        if (healthAttr != null) {
            boolean hasModifier = healthAttr.hasModifier(HEALTH_MODIFIER_ID);
            
            if (wearingFullSet && !hasModifier) {
                // Add double health (20 hearts base, +20 hearts = 40 hearts total)
                healthAttr.addTemporaryModifier(new EntityAttributeModifier(
                    HEALTH_MODIFIER_ID,
                    20.0,
                    EntityAttributeModifier.Operation.ADD_VALUE
                ));
                player.setHealth(player.getHealth() + 20.0f);
            } else if (!wearingFullSet && hasModifier) {
                // Remove health modifier
                healthAttr.removeModifier(HEALTH_MODIFIER_ID);
                if (player.getHealth() > player.getMaxHealth()) {
                    player.setHealth(player.getMaxHealth());
                }
            }
        }
        
        // Grow crops nearby (only check every 20 ticks for performance)
        if (wearingFullSet && world.getTime() % 20 == 0) {
            growNearbycrops(world, player);
        }
        
        super.inventoryTick(stack, world, entity, slot);
    }
    
    private void growNearbycrops(ServerWorld world, PlayerEntity player) {
        BlockPos playerPos = player.getBlockPos();
        int radius = 20;
        
        // Check blocks around player
        for (int x = -radius; x <= radius; x++) {
            for (int y = -2; y <= 2; y++) {
                for (int z = -radius; z <= radius; z++) {
                    BlockPos pos = playerPos.add(x, y, z);
                    BlockState state = world.getBlockState(pos);
                    Block block = state.getBlock();
                    
                    // If it's a crop and not fully grown, grow it
                    if (block instanceof CropBlock cropBlock) {
                        if (!cropBlock.isMature(state)) {
                            // 20% chance to grow each check (every second)
                            if (world.random.nextFloat() < 0.2f) {
                                world.setBlockState(pos, cropBlock.withAge(cropBlock.getAge(state) + 1), 2);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private boolean isWearingFullSet(PlayerEntity player) {
        ItemStack helmet = player.getEquippedStack(EquipmentSlot.HEAD);
        ItemStack chestplate = player.getEquippedStack(EquipmentSlot.CHEST);
        ItemStack leggings = player.getEquippedStack(EquipmentSlot.LEGS);
        ItemStack boots = player.getEquippedStack(EquipmentSlot.FEET);
        
        return helmet.getItem() instanceof ElarionArmorItem &&
               chestplate.getItem() instanceof ElarionArmorItem &&
               leggings.getItem() instanceof ElarionArmorItem &&
               boots.getItem() instanceof ElarionArmorItem;
    }

     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}