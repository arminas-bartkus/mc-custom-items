package com.arminas.customitems.items;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidFillable;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public class InfiniteBucketItem extends Item {
    private final Fluid fluid;
    
    public InfiniteBucketItem(Fluid fluid, Settings settings) {
        super(settings);
        this.fluid = fluid;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        Direction side = context.getSide();
        BlockPos placePos = pos.offset(side);
        PlayerEntity player = context.getPlayer();
        
        if (player != null && player.canPlaceOn(placePos, side, context.getStack())) {
            BlockState blockState = world.getBlockState(pos);
            BlockPos targetPos = blockState.getBlock() instanceof FluidFillable ? pos : placePos;
            
            if (this.placeFluid(player, world, targetPos, null)) {
                if (fluid == Fluids.LAVA) {
                    world.playSound(player, targetPos, SoundEvents.ITEM_BUCKET_EMPTY_LAVA, SoundCategory.BLOCKS, 1.0f, 1.0f);
                } else {
                    world.playSound(player, targetPos, SoundEvents.ITEM_BUCKET_EMPTY, SoundCategory.BLOCKS, 1.0f, 1.0f);
                }
                world.emitGameEvent(player, GameEvent.FLUID_PLACE, targetPos);
                return ActionResult.SUCCESS;
            }
        }
        
        return ActionResult.FAIL;
    }

    private boolean placeFluid(PlayerEntity player, World world, BlockPos pos, BlockHitResult hitResult) {
        BlockState blockState = world.getBlockState(pos);
        Block block = blockState.getBlock();
        boolean canPlace = blockState.isReplaceable();
        
        if (blockState.isAir() || canPlace || block instanceof FluidFillable) {
            if (!world.isClient) {
                if (block instanceof FluidFillable fluidFillable) {
                    fluidFillable.tryFillWithFluid(world, pos, blockState, fluid.getDefaultState());
                } else {
                    if (!blockState.isAir()) {
                        world.breakBlock(pos, true);
                    }
                    world.setBlockState(pos, fluid.getDefaultState().getBlockState(), 3);
                }
            }
            return true;
        }
        return false;
    }
     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}