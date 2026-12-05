package net.minecraft.network.packet.s2c.common;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import java.util.HashMap;
import java.util.Map;

public record CustomReportDetailsS2CPacket(Map<String, String> details) implements Packet<ClientCommonPacketListener> {
	private static int MAX_KEY_LENGTH;
	private static int MAX_VALUE_LENGTH;
	private static int MAX_DETAILS_SIZE;
	private static PacketCodec<ByteBuf, Map<String, String>> DETAILS_CODEC;
	public static PacketCodec<ByteBuf, CustomReportDetailsS2CPacket> CODEC;
	public PacketType<CustomReportDetailsS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
}
