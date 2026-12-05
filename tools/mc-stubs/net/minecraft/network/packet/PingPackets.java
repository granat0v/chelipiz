package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientPingResultPacketListener;
import net.minecraft.network.listener.ServerQueryPingPacketListener;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.util.Identifier;

public class PingPackets {
	public static PacketType<PingResultS2CPacket> PONG_RESPONSE;
	public static PacketType<QueryPingC2SPacket> PING_REQUEST;
	private static <T extends Packet<ClientPingResultPacketListener>>PacketType<T> s2c(String id) { throw new UnsupportedOperationException(); }
	private static <T extends Packet<ServerQueryPingPacketListener>>PacketType<T> c2s(String id) { throw new UnsupportedOperationException(); }
}
