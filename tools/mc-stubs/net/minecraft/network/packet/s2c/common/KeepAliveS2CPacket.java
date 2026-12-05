package net.minecraft.network.packet.s2c.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class KeepAliveS2CPacket implements Packet<ClientCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, KeepAliveS2CPacket> CODEC;
	private long id;
	public KeepAliveS2CPacket(long id) { throw new UnsupportedOperationException(); }
	public KeepAliveS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<KeepAliveS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientCommonPacketListener clientCommonPacketListener) { throw new UnsupportedOperationException(); }
	public long getId() { throw new UnsupportedOperationException(); }
	public KeepAliveS2CPacket() {}
}
