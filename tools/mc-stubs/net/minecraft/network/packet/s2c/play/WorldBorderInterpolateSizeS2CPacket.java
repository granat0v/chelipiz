package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.border.WorldBorder;

public class WorldBorderInterpolateSizeS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, WorldBorderInterpolateSizeS2CPacket> CODEC;
	private double size;
	private double sizeLerpTarget;
	private long sizeLerpTime;
	public WorldBorderInterpolateSizeS2CPacket(WorldBorder worldBorder) { throw new UnsupportedOperationException(); }
	public WorldBorderInterpolateSizeS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<WorldBorderInterpolateSizeS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public double getSize() { throw new UnsupportedOperationException(); }
	public double getSizeLerpTarget() { throw new UnsupportedOperationException(); }
	public long getSizeLerpTime() { throw new UnsupportedOperationException(); }
	public WorldBorderInterpolateSizeS2CPacket() {}
}
