package net.minecraft.network.packet.c2s.play;

import net.minecraft.block.entity.JigsawBlockEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class UpdateJigsawC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdateJigsawC2SPacket> CODEC;
	private BlockPos pos;
	private Identifier name;
	private Identifier target;
	private Identifier pool;
	private String finalState;
	private JigsawBlockEntity.Joint jointType;
	private int selectionPriority;
	private int placementPriority;
	public UpdateJigsawC2SPacket(BlockPos pos, Identifier name, Identifier target, Identifier pool, String finalState, JigsawBlockEntity.Joint jointType, int selectionPriority, int placementPriority) { throw new UnsupportedOperationException(); }
	public UpdateJigsawC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdateJigsawC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public Identifier getName() { throw new UnsupportedOperationException(); }
	public Identifier getTarget() { throw new UnsupportedOperationException(); }
	public Identifier getPool() { throw new UnsupportedOperationException(); }
	public String getFinalState() { throw new UnsupportedOperationException(); }
	public JigsawBlockEntity.Joint getJointType() { throw new UnsupportedOperationException(); }
	public int getSelectionPriority() { throw new UnsupportedOperationException(); }
	public int getPlacementPriority() { throw new UnsupportedOperationException(); }
	public UpdateJigsawC2SPacket() {}
}
