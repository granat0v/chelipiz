package net.minecraft.network.packet.s2c.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.*;
import java.util.List;

public record CustomPayloadS2CPacket(CustomPayload payload) implements Packet<ClientCommonPacketListener> {
	private static int MAX_PAYLOAD_SIZE;
	public static PacketCodec<RegistryByteBuf, CustomPayloadS2CPacket> PLAY_CODEC;
	public static PacketCodec<PacketByteBuf, CustomPayloadS2CPacket> CONFIGURATION_CODEC;
	public PacketType<CustomPayloadS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
}
