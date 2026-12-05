package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ServerHandshakePacketListener;
import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
import net.minecraft.util.Identifier;

public class HandshakePackets {
	public static PacketType<HandshakeC2SPacket> INTENTION;
	private static <T extends Packet<ServerHandshakePacketListener>>PacketType<T> c2s(String id) { throw new UnsupportedOperationException(); }
}
