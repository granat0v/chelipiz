package net.minecraft.network.packet.c2s.query;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerQueryPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.StatusPackets;

public class QueryRequestC2SPacket implements Packet<ServerQueryPacketListener> {
	public static QueryRequestC2SPacket INSTANCE;
	public static PacketCodec<ByteBuf, QueryRequestC2SPacket> CODEC;
	public QueryRequestC2SPacket() { throw new UnsupportedOperationException(); }
	public PacketType<QueryRequestC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerQueryPacketListener serverQueryPacketListener) { throw new UnsupportedOperationException(); }
}
