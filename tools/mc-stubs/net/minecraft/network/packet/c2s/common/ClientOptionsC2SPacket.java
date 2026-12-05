package net.minecraft.network.packet.c2s.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public record ClientOptionsC2SPacket(SyncedClientOptions options) implements Packet<ServerCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, ClientOptionsC2SPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ClientOptionsC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerCommonPacketListener listener) { throw new UnsupportedOperationException(); }
}
