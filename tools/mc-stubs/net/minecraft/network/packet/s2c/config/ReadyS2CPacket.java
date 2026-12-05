package net.minecraft.network.packet.s2c.config;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class ReadyS2CPacket implements Packet<ClientConfigurationPacketListener> {
	public static ReadyS2CPacket INSTANCE;
	public static PacketCodec<ByteBuf, ReadyS2CPacket> CODEC;
	public ReadyS2CPacket() { throw new UnsupportedOperationException(); }
	public PacketType<ReadyS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) { throw new UnsupportedOperationException(); }
	public boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
}
