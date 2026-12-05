package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.border.WorldBorder;

public class WorldBorderInitializeS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, WorldBorderInitializeS2CPacket> CODEC;
	private double centerX;
	private double centerZ;
	private double size;
	private double sizeLerpTarget;
	private long sizeLerpTime;
	private int maxRadius;
	private int warningBlocks;
	private int warningTime;
	public WorldBorderInitializeS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public WorldBorderInitializeS2CPacket(WorldBorder worldBorder) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<WorldBorderInitializeS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public double getCenterX() { throw new UnsupportedOperationException(); }
	public double getCenterZ() { throw new UnsupportedOperationException(); }
	public double getSizeLerpTarget() { throw new UnsupportedOperationException(); }
	public double getSize() { throw new UnsupportedOperationException(); }
	public long getSizeLerpTime() { throw new UnsupportedOperationException(); }
	public int getMaxRadius() { throw new UnsupportedOperationException(); }
	public int getWarningTime() { throw new UnsupportedOperationException(); }
	public int getWarningBlocks() { throw new UnsupportedOperationException(); }
	public WorldBorderInitializeS2CPacket() {}
}
