package com.arminas.customitems.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class MegaTorchBlock extends Block {
    
    // Same hitbox as vanilla torch
    protected static final VoxelShape SHAPE = Block.createCuboidShape(7.0, 0.0, 7.0, 9.0, 10.0, 9.0);

    public MegaTorchBlock(Settings settings) {
        super(settings);
    }
    
    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }
    
    @Override
    protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onBlockAdded(state, world, pos, oldState, notify);
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            // Place light blocks in a larger radius when torch is placed
            placeLightSources(serverWorld, pos);
        }
    }
    
    @Override
    protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
        // Remove light blocks when torch is broken or replaced
        if (!world.isClient) {
            removeLightSources(world, pos);
        }
        super.onStateReplaced(state, world, pos, moved);
    }
    
    @Override
    public BlockState onBreak(net.minecraft.world.World world, BlockPos pos, BlockState state, net.minecraft.entity.player.PlayerEntity player) {
        // Also remove light blocks when torch is broken by player
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            removeLightSources(serverWorld, pos);
        }
        return super.onBreak(world, pos, state, player);
    }
    
    private void placeLightSources(ServerWorld world, BlockPos center) {
        // Place light blocks in a circular radius (10x10 chunk area diameter)
        // WARNING: This places A LOT of blocks and may cause lag!
        int horizontalRadius = 80; // 80 blocks = 5 chunks in each direction = 10 chunks diameter
        int verticalRadius = 20;   // Reasonable vertical range
        int spacing = 4;           // Place light every 8 blocks to reduce lag
        
        int count = 0;
        for (int x = -horizontalRadius; x <= horizontalRadius; x += spacing) {
            for (int y = -verticalRadius; y <= verticalRadius; y += spacing) {
                for (int z = -horizontalRadius; z <= horizontalRadius; z += spacing) {
                    if (x == 0 && y == 0 && z == 0) continue; // Skip center
                    
                    // Calculate horizontal distance from center (circular check)
                    double horizontalDistance = Math.sqrt(x * x + z * z);
                    if (horizontalDistance > horizontalRadius) continue; // Skip if outside circle
                    
                    BlockPos lightPos = center.add(x, y, z);
                    BlockState currentState = world.getBlockState(lightPos);
                    
                    // Only place light in air blocks
                    if (currentState.isAir()) {
                        // Place invisible light block (level 15)
                        world.setBlockState(lightPos, Blocks.LIGHT.getDefaultState()
                            .with(net.minecraft.block.LightBlock.LEVEL_15, 15), 3);
                        count++;
                    }
                }
            }
        }
    }
    
    private void removeLightSources(ServerWorld world, BlockPos center) {
        // Remove ONLY light blocks in the same circular area
        int horizontalRadius = 80;
        int verticalRadius = 20;
        int spacing = 4;
        
        int count = 0;
        for (int x = -horizontalRadius; x <= horizontalRadius; x += spacing) {
            for (int y = -verticalRadius; y <= verticalRadius; y += spacing) {
                for (int z = -horizontalRadius; z <= horizontalRadius; z += spacing) {
                    // Calculate horizontal distance from center (circular check)
                    double horizontalDistance = Math.sqrt(x * x + z * z);
                    if (horizontalDistance > horizontalRadius) continue; // Skip if outside circle
                    
                    BlockPos lightPos = center.add(x, y, z);
                    BlockState state = world.getBlockState(lightPos);
                    
                    // Only remove if it's specifically a light block (invisible light source)
                    if (state.isOf(Blocks.LIGHT)) {
                        world.setBlockState(lightPos, Blocks.AIR.getDefaultState(), 3);
                        count++;
                    }
                }
            }
        }
    }
}