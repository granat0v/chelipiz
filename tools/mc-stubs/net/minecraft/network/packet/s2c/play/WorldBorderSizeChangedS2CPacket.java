package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.border.WorldBorder;

public class WorldBorderSizeChangedS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, WorldBorderSizeChangedS2CPacket> CODEC;
	private double sizeLerpTarget;
	public WorldBorderSizeChangedS2CPacket(WorldBorder worldBorder) { throw new UnsupportedOperationException(); }
	public WorldBorderSizeChangedS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<WorldBorderSizeChangedS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public double getSizeLerpTarget() { throw new UnsupportedOperationException(); }
	public WorldBorderSizeChangedS2CPacket() {}
}
