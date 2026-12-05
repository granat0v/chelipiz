package net.minecraft.network.packet.c2s.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.GameMode;

public record ChangeGameModeC2SPacket(GameMode mode) implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<ByteBuf, ChangeGameModeC2SPacket> CODEC;
	public PacketType<ChangeGameModeC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
}
