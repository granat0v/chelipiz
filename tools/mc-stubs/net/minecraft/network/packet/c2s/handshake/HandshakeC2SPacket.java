package net.minecraft.network.packet.c2s.handshake;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerHandshakePacketListener;
import net.minecraft.network.packet.HandshakePackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public record HandshakeC2SPacket(int protocolVersion, String address, int port, ConnectionIntent intendedState) implements Packet<ServerHandshakePacketListener> {
	public static PacketCodec<PacketByteBuf, HandshakeC2SPacket> CODEC;
	private static int MAX_ADDRESS_LENGTH;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<HandshakeC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerHandshakePacketListener serverHandshakePacketListener) { throw new UnsupportedOperationException(); }
	public boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
}
