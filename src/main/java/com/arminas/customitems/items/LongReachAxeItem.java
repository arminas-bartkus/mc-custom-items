package com.arminas.customitems.items;

import net.minecraft.block.BlockState;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class LongReachAxeItem extends Item {

    public LongReachAxeItem(Settings settings) {
        super(settings);
    }

    public static AttributeModifiersComponent createAttributeModifiers() {
        return AttributeModifiersComponent.builder()
            .add(
                EntityAttributes.BLOCK_INTERACTION_RANGE,
                new EntityAttributeModifier(
                    Identifier.of("customitems", "long_reach"),
                    10.0,
                    EntityAttributeModifier.Operation.ADD_VALUE
                ),
                AttributeModifierSlot.MAINHAND
            )
            .add(
                EntityAttributes.ATTACK_DAMAGE,
                new EntityAttributeModifier(
                    Identifier.ofVanilla("base_attack_damage"),
                    10.0, // Netherite axe has 10 attack damage
                    EntityAttributeModifier.Operation.ADD_VALUE
                ),
                AttributeModifierSlot.MAINHAND
            )
            .add(
                EntityAttributes.ATTACK_SPEED,
                new EntityAttributeModifier(
                    Identifier.ofVanilla("base_attack_speed"),
                    -3.0, // Netherite axe has -3.0 attack speed
                    EntityAttributeModifier.Operation.ADD_VALUE
                ),
                AttributeModifierSlot.MAINHAND
            )
            .build();
    }

    @Override
    public float getMiningSpeed(ItemStack stack, BlockState state) {
        // Netherite axe speed is 9.0, but you had 15.0 which is faster
        if (state.isIn(BlockTags.LOGS) || state.isIn(BlockTags.LEAVES)) {
            return 12.0f; // Faster than netherite (9.0), but not too OP
        }
        return 1.0f;
    }

    @Override
    public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
        // Only damage when mining wood-related blocks
        if (!world.isClient && (state.isIn(BlockTags.LOGS) || state.isIn(BlockTags.LEAVES))) {
            stack.damage(1, miner, LivingEntity.getSlotForHand(miner.getActiveHand()));
        }
        return true;
    }
    
    @Override
    public boolean isCorrectForDrops(ItemStack stack, BlockState state) {
        // Allow proper drops for axe-mineable blocks
        return state.isIn(BlockTags.AXE_MINEABLE);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}