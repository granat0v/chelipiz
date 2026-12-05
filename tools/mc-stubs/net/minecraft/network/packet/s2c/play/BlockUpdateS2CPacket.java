package net.minecraft.network.packet.s2c.play;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class BlockUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, BlockUpdateS2CPacket> CODEC;
	private BlockPos pos;
	private BlockState state;
	public BlockUpdateS2CPacket(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockUpdateS2CPacket(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PacketType<BlockUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockState getState() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public BlockUpdateS2CPacket() {}
}
