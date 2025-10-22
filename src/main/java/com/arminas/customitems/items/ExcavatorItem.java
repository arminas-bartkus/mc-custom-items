package com.arminas.customitems.items;

import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ExcavatorItem extends Item {
    
    public ExcavatorItem(Settings settings) {
        super(settings);
    }
    
    @Override
    public void onCraft(ItemStack stack, World world) {
        super.onCraft(stack, world);
        if (!world.isClient) {
            addSilkTouch(stack, world);
        }
    }
    
    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) {
        super.inventoryTick(stack, world, entity, slot);
        if (!stack.hasEnchantments()) {
            addSilkTouch(stack, world);
        }
    }

    @Override
    public float getMiningSpeed(ItemStack stack, BlockState state) {
        // Netherite tools have 9.0 speed, so let's match or exceed that
        if (state.isIn(BlockTags.PICKAXE_MINEABLE) || state.isIn(BlockTags.SHOVEL_MINEABLE)) {
            return 12.0f; // Faster than netherite (9.0)
        }
        return 1.0f;
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true;
    }

    @Override
    public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
        if (!world.isClient) {
            if (!stack.hasEnchantments()) {
                addSilkTouch(stack, world);
            }
            
            if (state.isIn(BlockTags.PICKAXE_MINEABLE) || state.isIn(BlockTags.SHOVEL_MINEABLE)) {
                stack.damage(1, miner, LivingEntity.getSlotForHand(miner.getActiveHand()));
            }
        }
        return true;
    }
    
    @Override
    public boolean isCorrectForDrops(ItemStack stack, BlockState state) {
        // Allow mining both pickaxe and shovel blocks at netherite level
        if (state.isIn(BlockTags.PICKAXE_MINEABLE) || state.isIn(BlockTags.SHOVEL_MINEABLE)) {
            // Can mine everything including netherite-level blocks
            return true;
        }
        return false;
    }
    
    private void addSilkTouch(ItemStack stack, World world) {
        RegistryWrapper.WrapperLookup registryLookup = world.getRegistryManager();
        RegistryWrapper<Enchantment> enchantmentRegistry = registryLookup.getOrThrow(RegistryKeys.ENCHANTMENT);
        
        RegistryEntry<Enchantment> silkTouch = enchantmentRegistry.getOrThrow(Enchantments.SILK_TOUCH);
        
        ItemEnchantmentsComponent.Builder builder = new ItemEnchantmentsComponent.Builder(
            stack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)
        );
        builder.add(silkTouch, 1);
        
        stack.set(DataComponentTypes.ENCHANTMENTS, builder.build());
    }

    public static AttributeModifiersComponent createAttributeModifiers() {
        return AttributeModifiersComponent.builder()
            .add(
                EntityAttributes.ATTACK_DAMAGE,
                new EntityAttributeModifier(
                    Identifier.ofVanilla("base_attack_damage"),
                    5.0,
                    EntityAttributeModifier.Operation.ADD_VALUE
                ),
                AttributeModifierSlot.MAINHAND
            )
            .add(
                EntityAttributes.ATTACK_SPEED,
                new EntityAttributeModifier(
                    Identifier.ofVanilla("base_attack_speed"),
                    -2.8,
                    EntityAttributeModifier.Operation.ADD_VALUE
                ),
                AttributeModifierSlot.MAINHAND
            )
            .build();
    }
    
}