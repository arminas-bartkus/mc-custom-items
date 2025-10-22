package com.arminas.customitems;

import com.arminas.customitems.network.StopJukeboxSoundPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.sound.SoundCategory;

public class CustomItemsClient implements ClientModInitializer {
    
    @Override
    public void onInitializeClient() {
        // Register packet receiver
        ClientPlayNetworking.registerGlobalReceiver(
            StopJukeboxSoundPayload.ID,
            (payload, context) -> {
                context.client().execute(() -> {
                    stopJukeboxSounds(context.client());
                });
            }
        );
    }
    
    private void stopJukeboxSounds(MinecraftClient client) {
        SoundManager soundManager = client.getSoundManager();
        
        // Stop all record sounds
        soundManager.stopSounds(null, SoundCategory.RECORDS);
    }
}