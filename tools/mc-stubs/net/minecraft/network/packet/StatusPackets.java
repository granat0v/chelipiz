package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientQueryPacketListener;
import net.minecraft.network.listener.ServerQueryPacketListener;
import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;
import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;
import net.minecraft.util.Identifier;

public class StatusPackets {
	public static PacketType<QueryResponseS2CPacket> STATUS_RESPONSE;
	public static PacketType<QueryRequestC2SPacket> STATUS_REQUEST;
	private static <T extends Packet<ClientQueryPacketListener>>PacketType<T> s2c(String id) { throw new UnsupportedOperationException(); }
	private static <T extends Packet<ServerQueryPacketListener>>PacketType<T> c2s(String id) { throw new UnsupportedOperationException(); }
}
