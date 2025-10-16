package com.arminas.customitems.items;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class MeskarArmorTickHandler {
    
    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            // Iterate through all players on the server
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                // Check if player is wearing full Meskar armor set
                if (MeskarArmorItem.hasFullSet(player)) {
                    // Apply Strength I to the player
                    player.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.STRENGTH, 
                        40, // 2 seconds worth of ticks
                        0,  // Amplifier 0 = Strength I
                        false, // Don't show ambient particles
                        false, // Don't show particles
                        true   // Show icon
                    ));

                    // Apply Weakness I to nearby players
                    MeskarArmorItem.applyWeaknessToNearbyPlayers(player, (ServerWorld) player.getWorld());
                }
            }
        });
    }
}