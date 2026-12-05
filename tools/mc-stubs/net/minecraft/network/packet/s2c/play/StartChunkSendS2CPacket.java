package net.minecraft.network.packet.s2c.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class StartChunkSendS2CPacket implements Packet<ClientPlayPacketListener> {
	public static StartChunkSendS2CPacket INSTANCE;
	public static PacketCodec<ByteBuf, StartChunkSendS2CPacket> CODEC;
	public StartChunkSendS2CPacket() { throw new UnsupportedOperationException(); }
	public PacketType<StartChunkSendS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
