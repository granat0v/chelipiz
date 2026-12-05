package net.minecraft.network.packet.c2s.config;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class ReadyC2SPacket implements Packet<ServerConfigurationPacketListener> {
	public static ReadyC2SPacket INSTANCE;
	public static PacketCodec<ByteBuf, ReadyC2SPacket> CODEC;
	public ReadyC2SPacket() { throw new UnsupportedOperationException(); }
	public PacketType<ReadyC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerConfigurationPacketListener listener) { throw new UnsupportedOperationException(); }
	public boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
}
