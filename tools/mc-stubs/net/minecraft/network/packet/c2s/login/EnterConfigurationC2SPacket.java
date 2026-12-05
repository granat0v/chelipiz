package net.minecraft.network.packet.c2s.login;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class EnterConfigurationC2SPacket implements Packet<ServerLoginPacketListener> {
	public static EnterConfigurationC2SPacket INSTANCE;
	public static PacketCodec<ByteBuf, EnterConfigurationC2SPacket> CODEC;
	public EnterConfigurationC2SPacket() { throw new UnsupportedOperationException(); }
	public PacketType<EnterConfigurationC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerLoginPacketListener serverLoginPacketListener) { throw new UnsupportedOperationException(); }
	public boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
}
