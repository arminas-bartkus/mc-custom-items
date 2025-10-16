package com.arminas.customitems.mixin;

import com.arminas.customitems.CustomItemsMod;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.world.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(ServerPlayerEntity.class)
public abstract class KeepInventoryTotemMixin {
    
    @Unique
    private List<ItemStack> customitems$savedInventory = null;
    @Unique
    private boolean customitems$hadTotem = false;
    
    @Inject(method = "onDeath", at = @At("HEAD"))
    private void checkAndSaveInventory(DamageSource damageSource, CallbackInfo ci) {
        ServerPlayerEntity player = (ServerPlayerEntity) (Object) this;
        ItemStack offhandStack = player.getEquippedStack(EquipmentSlot.OFFHAND);
        
        if (offhandStack.getItem() == CustomItemsMod.KEEP_INVENTORY_TOTEM) {
            customitems$hadTotem = true;
            
            int currentDamage = offhandStack.getDamage();
            int maxDamage = offhandStack.getMaxDamage();
            int remainingUses = maxDamage - currentDamage;
            
            // Temporarily enable keepInventory to prevent drops
            player.getWorld().getGameRules().get(GameRules.KEEP_INVENTORY).set(true, player.getServer());
            
            // Damage the totem
            offhandStack.damage(1, player, EquipmentSlot.OFFHAND);
            
            // Save ALL inventory slots
            customitems$savedInventory = new ArrayList<>();
            for (int i = 0; i < player.currentScreenHandler.slots.size(); i++) {
                ItemStack stack = player.currentScreenHandler.getSlot(i).getStack();
                customitems$savedInventory.add(stack.copy());
            }
            
            player.getWorld().playSound(null, player.getX(), player.getY(), player.getZ(), 
                SoundEvents.ITEM_TOTEM_USE, SoundCategory.PLAYERS, 1.0F, 1.0F);
        }
    }
    
    @Inject(method = "onDeath", at = @At("RETURN"))
    private void disableKeepInventory(DamageSource damageSource, CallbackInfo ci) {
        if (customitems$hadTotem) {
            ServerPlayerEntity player = (ServerPlayerEntity) (Object) this;
            // Disable keepInventory after death is processed
            player.getWorld().getGameRules().get(GameRules.KEEP_INVENTORY).set(false, player.getServer());
            customitems$hadTotem = false;
        }
    }
    
    @Inject(method = "copyFrom", at = @At("RETURN"))
    private void restoreInventoryAfterCopy(ServerPlayerEntity oldPlayer, boolean alive, CallbackInfo ci) {
        if (!alive) {
            try {
                KeepInventoryTotemMixin oldMixin = (KeepInventoryTotemMixin) (Object) oldPlayer;
                
                if (oldMixin.customitems$savedInventory != null) {
                    ServerPlayerEntity newPlayer = (ServerPlayerEntity) (Object) this;
                    
                    // Restore to currentScreenHandler slots
                    for (int i = 0; i < oldMixin.customitems$savedInventory.size() 
                         && i < newPlayer.currentScreenHandler.slots.size(); i++) {
                        newPlayer.currentScreenHandler.getSlot(i).setStack(
                            oldMixin.customitems$savedInventory.get(i).copy()
                        );
                    }
                    
                    // Mark inventory as changed
                    newPlayer.currentScreenHandler.sendContentUpdates();
                }
            } catch (Exception e) {
                // Safety
            }
        }
    }
}