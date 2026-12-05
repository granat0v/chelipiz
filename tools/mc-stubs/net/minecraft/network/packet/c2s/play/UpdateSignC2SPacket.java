package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;

public class UpdateSignC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdateSignC2SPacket> CODEC;
	private static int MAX_LINE_LENGTH;
	private BlockPos pos;
	private String[] text;
	private boolean front;
	public UpdateSignC2SPacket(BlockPos pos, boolean front, String line1, String line2, String line3, String line4) { throw new UnsupportedOperationException(); }
	public UpdateSignC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdateSignC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public boolean isFront() { throw new UnsupportedOperationException(); }
	public String[] getText() { throw new UnsupportedOperationException(); }
	public UpdateSignC2SPacket() {}
}
