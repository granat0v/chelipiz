package net.minecraft.network.packet.c2s.query;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerQueryPingPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PingPackets;

public class QueryPingC2SPacket implements Packet<ServerQueryPingPacketListener> {
	public static PacketCodec<ByteBuf, QueryPingC2SPacket> CODEC;
	private long startTime;
	public QueryPingC2SPacket(long startTime) { throw new UnsupportedOperationException(); }
	public QueryPingC2SPacket(ByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<QueryPingC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerQueryPingPacketListener serverQueryPingPacketListener) { throw new UnsupportedOperationException(); }
	public long getStartTime() { throw new UnsupportedOperationException(); }
	public QueryPingC2SPacket() {}
}
