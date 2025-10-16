package com.arminas.customitems.mixin;

import com.arminas.customitems.items.LongReachAxeItem;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerInteractionManager.class)
public class LongReachAxeRestrictionMixin {
    
    @Shadow
    public ServerPlayerEntity player;
    
    @Inject(method = "tryBreakBlock", at = @At("HEAD"), cancellable = true)
    private void restrictLongReachAxe(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        // Check if player is holding the long reach axe
        if (player.getMainHandStack().getItem() instanceof LongReachAxeItem) {
            BlockState state = player.getWorld().getBlockState(pos);
            double distance = player.getPos().distanceTo(pos.toCenterPos());
            
            // If they're breaking from extended range (>5 blocks)
            // and it's NOT wood or leaves, cancel it
            if (distance > 5.0 && !state.isIn(BlockTags.LOGS) && !state.isIn(BlockTags.LEAVES)) {
                cir.setReturnValue(false);
            }
        }
    }
}