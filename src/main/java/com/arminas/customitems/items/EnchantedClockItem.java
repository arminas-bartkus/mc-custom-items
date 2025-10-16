package com.arminas.customitems.items;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;

public class EnchantedClockItem extends Item {
    
    public EnchantedClockItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        
        if (!world.isClient && world instanceof ServerWorld serverWorld) {
            // Toggle the daylight cycle
            GameRules gameRules = serverWorld.getGameRules();
            boolean currentState = gameRules.getBoolean(GameRules.DO_DAYLIGHT_CYCLE);
            
            // Toggle it
            gameRules.get(GameRules.DO_DAYLIGHT_CYCLE).set(!currentState, serverWorld.getServer());
            
            // Send feedback to player
            if (!currentState) {
                user.sendMessage(Text.literal("§6Time is now flowing..."), true);
            } else {
                user.sendMessage(Text.literal("§6Time has been frozen!"), true);
            }
            
            // Play a sound or add cooldown if you want
            user.getItemCooldownManager().set(stack, 20);// 1 second cooldown
        }
        
        return ActionResult.SUCCESS;
    }

     @Override
    public boolean hasGlint(ItemStack stack) {
        return true; // Always show enchantment glint
    }
}