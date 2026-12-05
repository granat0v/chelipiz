package net.minecraft.network.packet.s2c.common;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.util.Identifier;

public record StoreCookieS2CPacket(Identifier key, byte payload) implements Packet<ClientCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, StoreCookieS2CPacket> CODEC;
	private static int MAX_COOKIE_LENGTH;
	public static PacketCodec<ByteBuf, byte[]> COOKIE_PACKET_CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<StoreCookieS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
}
