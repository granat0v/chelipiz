package net.minecraft.network.packet.c2s.common;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public class KeepAliveC2SPacket implements Packet<ServerCommonPacketListener> {
	public static PacketCodec<PacketByteBuf, KeepAliveC2SPacket> CODEC;
	private long id;
	public KeepAliveC2SPacket(long id) { throw new UnsupportedOperationException(); }
	public KeepAliveC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<KeepAliveC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerCommonPacketListener listener) { throw new UnsupportedOperationException(); }
	public long getId() { throw new UnsupportedOperationException(); }
	public KeepAliveC2SPacket() {}
}
