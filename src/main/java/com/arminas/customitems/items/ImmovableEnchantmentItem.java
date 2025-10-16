package com.arminas.customitems.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ImmovableEnchantmentItem extends Item {
    
    public ImmovableEnchantmentItem(Settings settings) {
        super(settings);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Make it glow like an enchanted book
    }
    
}