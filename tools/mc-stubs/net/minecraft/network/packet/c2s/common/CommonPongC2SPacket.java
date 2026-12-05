package net.minecraft.network.packet.c2s.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class CommonPongC2SPacket implements Packet<ServerCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, CommonPongC2SPacket> CODEC;
	private int parameter;
	public CommonPongC2SPacket(int parameter) { throw new UnsupportedOperationException(); }
	public CommonPongC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<CommonPongC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerCommonPacketListener listener) { throw new UnsupportedOperationException(); }
	public int getParameter() { throw new UnsupportedOperationException(); }
	public CommonPongC2SPacket() {}
}
