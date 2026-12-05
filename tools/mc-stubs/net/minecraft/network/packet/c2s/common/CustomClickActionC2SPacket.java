package net.minecraft.network.packet.c2s.common;

import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ServerCommonPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.util.Identifier;
import java.util.Optional;

public record CustomClickActionC2SPacket(Identifier id, Optional<NbtElement> payload) implements Packet<ServerCommonPacketListener> {
	private static PacketCodec<ByteBuf, Optional<NbtElement>> PAYLOAD_CODEC;
	public static PacketCodec<ByteBuf, CustomClickActionC2SPacket> CODEC;
	public PacketType<CustomClickActionC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerCommonPacketListener listener) { throw new UnsupportedOperationException(); }
}
