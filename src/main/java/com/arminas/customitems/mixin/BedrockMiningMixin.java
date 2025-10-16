package com.arminas.customitems.mixin;

import com.arminas.customitems.CustomItemsMod;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.AbstractBlockState.class)
public class BedrockMiningMixin {
    
    @Inject(method = "getHardness", at = @At("HEAD"), cancellable = true)
    private void makeBedrockMinable(BlockView world, BlockPos pos, CallbackInfoReturnable<Float> cir) {
        BlockState state = (BlockState) (Object) this;
        
        // Check if this is bedrock
        if (state.isOf(Blocks.BEDROCK)) {
            // Check if a player near this position is holding our bedrock pickaxe
            if (world instanceof net.minecraft.world.World) {
                net.minecraft.world.World actualWorld = (net.minecraft.world.World) world;
                
                // Find nearby players (within 10 blocks)
                for (PlayerEntity player : actualWorld.getPlayers()) {
                    if (player.squaredDistanceTo(pos.getX(), pos.getY(), pos.getZ()) < 100) {
                        // Check if they're holding the bedrock pickaxe
                        if (player.getMainHandStack().getItem() == CustomItemsMod.BEDROCK_PICKAXE) {
                            cir.setReturnValue(3.0f); // Make it mineable (similar to stone)
                            return;
                        }
                    }
                }
            }
        }
    }
}