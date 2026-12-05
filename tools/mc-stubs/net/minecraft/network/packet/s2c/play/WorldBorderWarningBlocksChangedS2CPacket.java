package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.border.WorldBorder;

public class WorldBorderWarningBlocksChangedS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, WorldBorderWarningBlocksChangedS2CPacket> CODEC;
	private int warningBlocks;
	public WorldBorderWarningBlocksChangedS2CPacket(WorldBorder worldBorder) { throw new UnsupportedOperationException(); }
	public WorldBorderWarningBlocksChangedS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<WorldBorderWarningBlocksChangedS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getWarningBlocks() { throw new UnsupportedOperationException(); }
	public WorldBorderWarningBlocksChangedS2CPacket() {}
}
