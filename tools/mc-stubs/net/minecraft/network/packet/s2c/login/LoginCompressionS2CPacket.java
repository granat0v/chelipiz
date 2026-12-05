package net.minecraft.network.packet.s2c.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class LoginCompressionS2CPacket implements Packet<ClientLoginPacketListener> {
	public static PacketCodec<PacketByteBuf, LoginCompressionS2CPacket> CODEC;
	private int compressionThreshold;
	public LoginCompressionS2CPacket(int compressionThreshold) { throw new UnsupportedOperationException(); }
	public LoginCompressionS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LoginCompressionS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientLoginPacketListener clientLoginPacketListener) { throw new UnsupportedOperationException(); }
	public int getCompressionThreshold() { throw new UnsupportedOperationException(); }
	public LoginCompressionS2CPacket() {}
}
