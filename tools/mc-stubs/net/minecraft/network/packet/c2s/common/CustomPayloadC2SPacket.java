package net.minecraft.network.packet.c2s.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerCommonPacketListener;
import net.minecraft.network.packet.*;
import java.util.List;

public record CustomPayloadC2SPacket(CustomPayload payload) implements Packet<ServerCommonPacketListener> {
	private static int MAX_PAYLOAD_SIZE;
	public static PacketCodec<PacketByteBuf, CustomPayloadC2SPacket> CODEC;
	public PacketType<CustomPayloadC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerCommonPacketListener listener) { throw new UnsupportedOperationException(); }
}
