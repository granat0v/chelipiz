package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class QueryEntityNbtC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, QueryEntityNbtC2SPacket> CODEC;
	private int transactionId;
	private int entityId;
	public QueryEntityNbtC2SPacket(int transactionId, int entityId) { throw new UnsupportedOperationException(); }
	public QueryEntityNbtC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<QueryEntityNbtC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getTransactionId() { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public QueryEntityNbtC2SPacket() {}
}
