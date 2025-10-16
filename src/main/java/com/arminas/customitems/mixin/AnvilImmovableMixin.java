package com.arminas.customitems.mixin;

import com.arminas.customitems.CustomItemsMod;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.Property;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilScreenHandler.class)
public abstract class AnvilImmovableMixin {
    
    @Shadow @Final private Property levelCost;
    
    @Shadow public abstract void updateResult();
    
    @Inject(method = "updateResult", at = @At("RETURN"))
    private void addImmovableEnchantment(CallbackInfo ci) {
        AnvilScreenHandler handler = (AnvilScreenHandler) (Object) this;
        
        ItemStack leftStack = handler.getSlot(0).getStack();
        ItemStack rightStack = handler.getSlot(1).getStack();
        ItemStack outputStack = handler.getSlot(2).getStack();
        
        // Check if we're combining armor with our immovable enchantment book
        if (rightStack.getItem() == CustomItemsMod.IMMOVABLE_ENCHANTMENT && 
            !leftStack.isEmpty() && 
            (leftStack.getItem().getComponents().contains(DataComponentTypes.MAX_DAMAGE) || 
             leftStack.getItem().toString().contains("armor"))) {
            
            // Create result with immovable enchantment
            ItemStack result = leftStack.copy();
            NbtCompound nbt = result.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT).copyNbt();
            nbt.putBoolean("immovable", true);
            result.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
            result.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
            
            // Add lore to show it has the enchantment
            result.set(DataComponentTypes.LORE, new net.minecraft.component.type.LoreComponent(
                java.util.List.of(Text.literal("§5Immovable"))
            ));
            
            handler.getSlot(2).setStack(result);
            this.levelCost.set(5); // Set anvil cost to 5 levels
        }
    }
}