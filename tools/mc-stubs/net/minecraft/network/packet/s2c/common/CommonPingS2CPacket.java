package net.minecraft.network.packet.s2c.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class CommonPingS2CPacket implements Packet<ClientCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, CommonPingS2CPacket> CODEC;
	private int parameter;
	public CommonPingS2CPacket(int parameter) { throw new UnsupportedOperationException(); }
	public CommonPingS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<CommonPingS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
	public int getParameter() { throw new UnsupportedOperationException(); }
	public CommonPingS2CPacket() {}
}
