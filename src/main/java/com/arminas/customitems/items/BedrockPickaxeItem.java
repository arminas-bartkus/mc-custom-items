package com.arminas.customitems.items;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BedrockPickaxeItem extends Item {
    
    public BedrockPickaxeItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
        // Damage the pickaxe
        if (!world.isClient && state.getHardness(world, pos) != 0.0F) {
            stack.damage(1, miner, LivingEntity.getSlotForHand(miner.getActiveHand()));
        }
        return true;
    }

    @Override
    public float getMiningSpeed(ItemStack stack, BlockState state) {
        // Fast mining speed for bedrock
        if (state.isOf(Blocks.BEDROCK)) {
            return 15.0f;
        }
        return 1.0f;
    }
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}
    