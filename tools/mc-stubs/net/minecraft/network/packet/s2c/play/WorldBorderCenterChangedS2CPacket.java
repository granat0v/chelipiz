package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.border.WorldBorder;

public class WorldBorderCenterChangedS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, WorldBorderCenterChangedS2CPacket> CODEC;
	private double centerX;
	private double centerZ;
	public WorldBorderCenterChangedS2CPacket(WorldBorder worldBorder) { throw new UnsupportedOperationException(); }
	public WorldBorderCenterChangedS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<WorldBorderCenterChangedS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public double getCenterZ() { throw new UnsupportedOperationException(); }
	public double getCenterX() { throw new UnsupportedOperationException(); }
	public WorldBorderCenterChangedS2CPacket() {}
}
