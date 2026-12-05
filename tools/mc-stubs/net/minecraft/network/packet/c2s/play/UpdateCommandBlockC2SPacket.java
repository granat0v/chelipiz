package net.minecraft.network.packet.c2s.play;

import net.minecraft.block.entity.CommandBlockBlockEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;

public class UpdateCommandBlockC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdateCommandBlockC2SPacket> CODEC;
	private static int TRACK_OUTPUT_MASK;
	private static int CONDITIONAL_MASK;
	private static int ALWAYS_ACTIVE_MASK;
	private BlockPos pos;
	private String command;
	private boolean trackOutput;
	private boolean conditional;
	private boolean alwaysActive;
	private CommandBlockBlockEntity.Type type;
	public UpdateCommandBlockC2SPacket(BlockPos pos, String command, CommandBlockBlockEntity.Type type, boolean trackOutput, boolean conditional, boolean alwaysActive) { throw new UnsupportedOperationException(); }
	public UpdateCommandBlockC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdateCommandBlockC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public String getCommand() { throw new UnsupportedOperationException(); }
	public boolean shouldTrackOutput() { throw new UnsupportedOperationException(); }
	public boolean isConditional() { throw new UnsupportedOperationException(); }
	public boolean isAlwaysActive() { throw new UnsupportedOperationException(); }
	public CommandBlockBlockEntity.Type getType() { throw new UnsupportedOperationException(); }
	public UpdateCommandBlockC2SPacket() {}
}
