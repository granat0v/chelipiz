package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.listener.ServerLoginPacketListener;
import net.minecraft.network.packet.c2s.login.EnterConfigurationC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginKeyC2SPacket;
import net.minecraft.network.packet.c2s.login.LoginQueryResponseC2SPacket;
import net.minecraft.network.packet.s2c.login.*;
import net.minecraft.util.Identifier;

public class LoginPackets {
	public static PacketType<LoginQueryRequestS2CPacket> CUSTOM_QUERY;
	public static PacketType<LoginSuccessS2CPacket> LOGIN_FINISHED;
	public static PacketType<LoginHelloS2CPacket> HELLO_S2C;
	public static PacketType<LoginCompressionS2CPacket> LOGIN_COMPRESSION;
	public static PacketType<LoginDisconnectS2CPacket> LOGIN_DISCONNECT;
	public static PacketType<LoginQueryResponseC2SPacket> CUSTOM_QUERY_ANSWER;
	public static PacketType<LoginHelloC2SPacket> HELLO_C2S;
	public static PacketType<LoginKeyC2SPacket> KEY;
	public static PacketType<EnterConfigurationC2SPacket> LOGIN_ACKNOWLEDGED;
	private static <T extends Packet<ClientLoginPacketListener>>PacketType<T> s2c(String id) { throw new UnsupportedOperationException(); }
	private static <T extends Packet<ServerLoginPacketListener>>PacketType<T> c2s(String id) { throw new UnsupportedOperationException(); }
}
