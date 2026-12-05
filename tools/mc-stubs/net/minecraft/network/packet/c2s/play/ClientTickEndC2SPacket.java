package net.minecraft.network.packet.c2s.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public record ClientTickEndC2SPacket() implements Packet<ServerPlayPacketListener> {
	public static ClientTickEndC2SPacket INSTANCE;
	public static PacketCodec<ByteBuf, ClientTickEndC2SPacket> CODEC;
	public PacketType<ClientTickEndC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
}
