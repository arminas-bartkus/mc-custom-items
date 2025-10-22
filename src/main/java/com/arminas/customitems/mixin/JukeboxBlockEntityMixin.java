package com.arminas.customitems.mixin;

import com.arminas.customitems.items.MusicDiscOfLoveItem;
import net.minecraft.block.entity.JukeboxBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(JukeboxBlockEntity.class)
public abstract class JukeboxBlockEntityMixin {
    
    @Shadow
    public abstract ItemStack getStack();
    
    @Inject(method = "dropRecord", at = @At("HEAD"))
    private void onDropRecord(CallbackInfo ci) {
        JukeboxBlockEntity jukebox = (JukeboxBlockEntity)(Object)this;
        World world = jukebox.getWorld();
        BlockPos pos = jukebox.getPos();
        
        if (world instanceof ServerWorld serverWorld) {
            ItemStack record = this.getStack();
            
            // Check if it's our custom disc
            if (record.getItem() instanceof MusicDiscOfLoveItem) {
                // Stop the breeding effect
                MusicDiscOfLoveItem.stopBreeding(pos);
                
                // Stop the sound on all clients
                MusicDiscOfLoveItem.stopSound(serverWorld, pos);
            }
        }
    }
    
    @Inject(method = "setStack", at = @At("HEAD"))
    private void onSetStack(ItemStack stack, CallbackInfo ci) {
        JukeboxBlockEntity jukebox = (JukeboxBlockEntity)(Object)this;
        World world = jukebox.getWorld();
        BlockPos pos = jukebox.getPos();
        
        // If clearing the stack (empty), stop breeding
        if (world instanceof ServerWorld serverWorld) {
            ItemStack currentStack = this.getStack();
            
            if (currentStack.getItem() instanceof MusicDiscOfLoveItem && stack.isEmpty()) {
                MusicDiscOfLoveItem.stopBreeding(pos);
                MusicDiscOfLoveItem.stopSound(serverWorld, pos);
            }
        }
    }
}