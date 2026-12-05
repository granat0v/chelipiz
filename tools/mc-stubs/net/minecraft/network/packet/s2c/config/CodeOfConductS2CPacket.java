package net.minecraft.network.packet.s2c.config;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public record CodeOfConductS2CPacket(String codeOfConduct) implements Packet<ClientConfigurationPacketListener> {
	public static PacketCodec<ByteBuf, CodeOfConductS2CPacket> CODEC;
	public PacketType<CodeOfConductS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) { throw new UnsupportedOperationException(); }
}
