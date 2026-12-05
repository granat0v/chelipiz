package net.minecraft.network.packet.c2s.play;

import net.minecraft.block.enums.TestBlockMode;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.BlockPos;

public record SetTestBlockC2SPacket(BlockPos position, TestBlockMode mode, String message) implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, SetTestBlockC2SPacket> CODEC;
	public PacketType<SetTestBlockC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
}
