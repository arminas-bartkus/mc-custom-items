package com.arminas.customitems.mixin;

import com.arminas.customitems.CustomItemsMod;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HostileEntity.class)
public class MegaTorchSpawnPreventionMixin {
    
    @Inject(method = "canSpawnInDark", at = @At("HEAD"), cancellable = true)
    private static void preventSpawnNearMegaTorch(EntityType<? extends HostileEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random, CallbackInfoReturnable<Boolean> cir) {
        // Optimized for SMP servers - reduced search area and smarter searching
        int horizontalRadius = 64; // Reduced from 80 for better performance
        int verticalRadius = 24;   // Reduced vertical search
        int searchStep = 16;       // Increased step size for better performance
        
        BlockPos.Mutable mutable = new BlockPos.Mutable();
        
        // Search in expanding rings for early exit
        for (int distance = 0; distance <= horizontalRadius; distance += searchStep) {
            // Check horizontal ring at current Y level first (most likely)
            for (int angle = 0; angle < 360; angle += 45) {
                double rad = Math.toRadians(angle);
                int x = (int)(distance * Math.cos(rad));
                int z = (int)(distance * Math.sin(rad));
                
                mutable.set(pos.getX() + x, pos.getY(), pos.getZ() + z);
                if (world.getBlockState(mutable).isOf(CustomItemsMod.MEGA_TORCH_BLOCK)) {
                    cir.setReturnValue(false);
                    return;
                }
            }
            
            // Then check above and below
            for (int y = -verticalRadius; y <= verticalRadius; y += searchStep) {
                if (y == 0) continue; // Already checked
                
                for (int angle = 0; angle < 360; angle += 45) {
                    double rad = Math.toRadians(angle);
                    int x = (int)(distance * Math.cos(rad));
                    int z = (int)(distance * Math.sin(rad));
                    
                    mutable.set(pos.getX() + x, pos.getY() + y, pos.getZ() + z);
                    if (world.getBlockState(mutable).isOf(CustomItemsMod.MEGA_TORCH_BLOCK)) {
                        cir.setReturnValue(false);
                        return;
                    }
                }
            }
        }
    }
}