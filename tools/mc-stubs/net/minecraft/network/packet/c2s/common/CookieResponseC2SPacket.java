package net.minecraft.network.packet.c2s.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerCookieResponsePacketListener;
import net.minecraft.network.packet.CookiePackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.s2c.common.StoreCookieS2CPacket;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public record CookieResponseC2SPacket(Identifier key, byte payload) implements Packet<ServerCookieResponsePacketListener> {
	public static PacketCodec<PacketByteBuf, CookieResponseC2SPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<CookieResponseC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerCookieResponsePacketListener listener) { throw new UnsupportedOperationException(); }
}
