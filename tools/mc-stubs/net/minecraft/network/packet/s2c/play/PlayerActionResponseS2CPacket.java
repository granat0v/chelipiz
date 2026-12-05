package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public record PlayerActionResponseS2CPacket(int sequence) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, PlayerActionResponseS2CPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerActionResponseS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
