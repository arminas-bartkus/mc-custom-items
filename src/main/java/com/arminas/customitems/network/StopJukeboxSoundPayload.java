package com.arminas.customitems.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public record StopJukeboxSoundPayload(BlockPos pos) implements CustomPayload {
    public static final CustomPayload.Id<StopJukeboxSoundPayload> ID = 
        new CustomPayload.Id<>(Identifier.of("customitems", "stop_jukebox_sound"));
    
    public static final PacketCodec<RegistryByteBuf, StopJukeboxSoundPayload> CODEC = 
        PacketCodec.tuple(
            BlockPos.PACKET_CODEC, StopJukeboxSoundPayload::pos,
            StopJukeboxSoundPayload::new
        );

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
    
    public static void register() {
        PayloadTypeRegistry.playS2C().register(ID, CODEC);
    }
}