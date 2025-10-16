package com.arminas.customitems.items;

import net.minecraft.block.Blocks;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class VoidHoleItem extends Item {
    
    public VoidHoleItem(Settings settings) {
        super(settings);
    }

    @Override
    public void onItemEntityDestroyed(ItemEntity entity) {
        World world = entity.getWorld();
        
        if (!world.isClient && world instanceof ServerWorld) {
            BlockPos pos = entity.getBlockPos();
            
            // Create a 3x3 hole down to bedrock
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    for (int y = pos.getY(); y >= world.getBottomY(); y--) {
                        BlockPos targetPos = new BlockPos(pos.getX() + x, y, pos.getZ() + z);
                        if (!world.getBlockState(targetPos).isOf(Blocks.BEDROCK)) {
                            world.setBlockState(targetPos, Blocks.AIR.getDefaultState());
                        }
                    }
                }
            }
        }
        
        super.onItemEntityDestroyed(entity);
    }
}