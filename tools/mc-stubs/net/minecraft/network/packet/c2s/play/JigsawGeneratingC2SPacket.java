package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;

public class JigsawGeneratingC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, JigsawGeneratingC2SPacket> CODEC;
	private BlockPos pos;
	private int maxDepth;
	private boolean keepJigsaws;
	public JigsawGeneratingC2SPacket(BlockPos pos, int maxDepth, boolean keepJigsaws) { throw new UnsupportedOperationException(); }
	public JigsawGeneratingC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<JigsawGeneratingC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public int getMaxDepth() { throw new UnsupportedOperationException(); }
	public boolean shouldKeepJigsaws() { throw new UnsupportedOperationException(); }
	public JigsawGeneratingC2SPacket() {}
}
