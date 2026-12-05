package net.minecraft.network.packet.s2c.play;

import net.minecraft.block.Block;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;

public class BlockEventS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, BlockEventS2CPacket> CODEC;
	private BlockPos pos;
	private int type;
	private int data;
	private Block block;
	public BlockEventS2CPacket(BlockPos pos, Block block, int type, int data) { throw new UnsupportedOperationException(); }
	public BlockEventS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<BlockEventS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public int getType() { throw new UnsupportedOperationException(); }
	public int getData() { throw new UnsupportedOperationException(); }
	public Block getBlock() { throw new UnsupportedOperationException(); }
	public BlockEventS2CPacket() {}
}
