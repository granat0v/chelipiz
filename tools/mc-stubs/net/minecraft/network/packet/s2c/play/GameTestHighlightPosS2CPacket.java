package net.minecraft.network.packet.s2c.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;

public record GameTestHighlightPosS2CPacket(BlockPos absolutePos, BlockPos relativePos) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<ByteBuf, GameTestHighlightPosS2CPacket> PACKET_CODEC;
	public PacketType<GameTestHighlightPosS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
