package net.minecraft.network.packet.s2c.query;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPingResultPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PingPackets;

public record PingResultS2CPacket(long startTime) implements Packet<ClientPingResultPacketListener> {
	public static PacketCodec<PacketByteBuf, PingResultS2CPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PingResultS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPingResultPacketListener clientPingResultPacketListener) { throw new UnsupportedOperationException(); }
}
