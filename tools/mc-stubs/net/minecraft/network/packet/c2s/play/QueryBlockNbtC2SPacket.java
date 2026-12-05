package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;

public class QueryBlockNbtC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, QueryBlockNbtC2SPacket> CODEC;
	private int transactionId;
	private BlockPos pos;
	public QueryBlockNbtC2SPacket(int transactionId, BlockPos pos) { throw new UnsupportedOperationException(); }
	public QueryBlockNbtC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<QueryBlockNbtC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getTransactionId() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public QueryBlockNbtC2SPacket() {}
}
