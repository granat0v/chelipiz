package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.listener.ServerCommonPacketListener;
import net.minecraft.network.packet.c2s.common.*;
import net.minecraft.network.packet.s2c.common.*;
import net.minecraft.util.Identifier;

public class CommonPackets {
	public static PacketType<ClearDialogS2CPacket> CLEAR_DIALOG;
	public static PacketType<CustomPayloadS2CPacket> CUSTOM_PAYLOAD_S2C;
	public static PacketType<CustomReportDetailsS2CPacket> CUSTOM_REPORT_DETAILS;
	public static PacketType<DisconnectS2CPacket> DISCONNECT;
	public static PacketType<KeepAliveS2CPacket> KEEP_ALIVE_S2C;
	public static PacketType<CommonPingS2CPacket> PING;
	public static PacketType<ResourcePackRemoveS2CPacket> RESOURCE_PACK_POP;
	public static PacketType<ResourcePackSendS2CPacket> RESOURCE_PACK_PUSH;
	public static PacketType<ServerLinksS2CPacket> SERVER_LINKS;
	public static PacketType<ShowDialogS2CPacket> SHOW_DIALOG;
	public static PacketType<StoreCookieS2CPacket> STORE_COOKIE;
	public static PacketType<ServerTransferS2CPacket> TRANSFER;
	public static PacketType<SynchronizeTagsS2CPacket> UPDATE_TAGS;
	public static PacketType<ClientOptionsC2SPacket> CLIENT_INFORMATION;
	public static PacketType<CustomPayloadC2SPacket> CUSTOM_PAYLOAD_C2S;
	public static PacketType<KeepAliveC2SPacket> KEEP_ALIVE_C2S;
	public static PacketType<CommonPongC2SPacket> PONG;
	public static PacketType<ResourcePackStatusC2SPacket> RESOURCE_PACK;
	public static PacketType<CustomClickActionC2SPacket> CUSTOM_CLICK_ACTION;
	private static <T extends Packet<ClientCommonPacketListener>>PacketType<T> s2c(String id) { throw new UnsupportedOperationException(); }
	private static <T extends Packet<ServerCommonPacketListener>>PacketType<T> c2s(String id) { throw new UnsupportedOperationException(); }
}
