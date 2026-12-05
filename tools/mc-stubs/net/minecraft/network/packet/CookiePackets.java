package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientCookieRequestPacketListener;
import net.minecraft.network.listener.ServerCookieResponsePacketListener;
import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
import net.minecraft.network.packet.s2c.common.CookieRequestS2CPacket;
import net.minecraft.util.Identifier;

public class CookiePackets {
	public static PacketType<CookieRequestS2CPacket> COOKIE_REQUEST;
	public static PacketType<CookieResponseC2SPacket> COOKIE_RESPONSE;
	private static <T extends Packet<ClientCookieRequestPacketListener>>PacketType<T> s2c(String id) { throw new UnsupportedOperationException(); }
	private static <T extends Packet<ServerCookieResponsePacketListener>>PacketType<T> c2s(String id) { throw new UnsupportedOperationException(); }
}
