package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public class PlayerInteractBlockC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, PlayerInteractBlockC2SPacket> CODEC;
	private BlockHitResult blockHitResult;
	private Hand hand;
	private int sequence;
	public PlayerInteractBlockC2SPacket(Hand hand, BlockHitResult blockHitResult, int sequence) { throw new UnsupportedOperationException(); }
	public PlayerInteractBlockC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerInteractBlockC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Hand getHand() { throw new UnsupportedOperationException(); }
	public BlockHitResult getBlockHitResult() { throw new UnsupportedOperationException(); }
	public int getSequence() { throw new UnsupportedOperationException(); }
	public PlayerInteractBlockC2SPacket() {}
}
