package net.minecraft.world.debug.data;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record GameEventListenerDebugData(int listenerRadius) {
	public static PacketCodec<RegistryByteBuf, GameEventListenerDebugData> PACKET_CODEC;
}
