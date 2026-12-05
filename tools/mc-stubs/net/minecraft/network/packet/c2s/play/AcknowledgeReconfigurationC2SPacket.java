package net.minecraft.network.packet.c2s.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class AcknowledgeReconfigurationC2SPacket implements Packet<ServerPlayPacketListener> {
	public static AcknowledgeReconfigurationC2SPacket INSTANCE;
	public static PacketCodec<ByteBuf, AcknowledgeReconfigurationC2SPacket> CODEC;
	public AcknowledgeReconfigurationC2SPacket() { throw new UnsupportedOperationException(); }
	public PacketType<AcknowledgeReconfigurationC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
}
