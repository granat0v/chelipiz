package net.minecraft.network.packet.s2c.config;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class ResetChatS2CPacket implements Packet<ClientConfigurationPacketListener> {
	public static ResetChatS2CPacket INSTANCE;
	public static PacketCodec<ByteBuf, ResetChatS2CPacket> CODEC;
	public ResetChatS2CPacket() { throw new UnsupportedOperationException(); }
	public PacketType<ResetChatS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) { throw new UnsupportedOperationException(); }
}
