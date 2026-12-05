package net.minecraft.network.packet.s2c.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public record ServerTransferS2CPacket(String host, int port) implements Packet<ClientCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, ServerTransferS2CPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ServerTransferS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
}
