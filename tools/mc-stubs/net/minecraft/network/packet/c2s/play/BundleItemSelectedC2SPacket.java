package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public record BundleItemSelectedC2SPacket(int slotId, int selectedItemIndex) implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, BundleItemSelectedC2SPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<BundleItemSelectedC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
}
