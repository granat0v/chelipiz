package net.minecraft.network.packet.s2c.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCookieRequestPacketListener;
import net.minecraft.network.packet.CookiePackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.util.Identifier;

public record CookieRequestS2CPacket(Identifier key) implements Packet<ClientCookieRequestPacketListener> {
	public static PacketCodec<PacketByteBuf, CookieRequestS2CPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<CookieRequestS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCookieRequestPacketListener clientCookieRequestPacketListener) { throw new UnsupportedOperationException(); }
}
