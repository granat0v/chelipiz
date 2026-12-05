package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;

public class WorldEventS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, WorldEventS2CPacket> CODEC;
	private int eventId;
	private BlockPos pos;
	private int data;
	private boolean global;
	public WorldEventS2CPacket(int eventId, BlockPos pos, int data, boolean global) { throw new UnsupportedOperationException(); }
	public WorldEventS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<WorldEventS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean isGlobal() { throw new UnsupportedOperationException(); }
	public int getEventId() { throw new UnsupportedOperationException(); }
	public int getData() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public WorldEventS2CPacket() {}
}
