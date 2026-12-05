package net.minecraft.network.packet.s2c.common;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.server.ServerLinks;
import java.util.List;

public record ServerLinksS2CPacket(List<ServerLinks.StringifiedEntry> links) implements Packet<ClientCommonPacketListener> {
	public static PacketCodec<ByteBuf, ServerLinksS2CPacket> CODEC;
	public PacketType<ServerLinksS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
}
