package com.arminas.customitems.mixin;

import com.arminas.customitems.CustomItemsMod;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LevitationBootsMixin {
    
    @Shadow protected boolean jumping;
    
    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        
        // Only apply to players
        if (!(entity instanceof PlayerEntity player)) return;
        
        // Check if wearing levitation boots
        if (player.getEquippedStack(EquipmentSlot.FEET).getItem() == CustomItemsMod.LEVITATION_BOOTS) {
            // Allow climbing walls like a horse climbs blocks - smooth upward movement
            if (player.horizontalCollision && !player.isOnGround()) {
                // Horse-like climbing: smooth 0.2 blocks/tick upward motion
                player.setVelocity(player.getVelocity().x, 0.2, player.getVelocity().z);
                player.velocityModified = true;
            }
            
            // If jumping against a wall, boost upward (like a horse jumping up blocks)
            if (player.horizontalCollision && this.jumping && !player.isSneaking()) {
                player.setVelocity(player.getVelocity().x, 0.4, player.getVelocity().z);
                player.velocityModified = true;
            }
        }
    }
}