package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.message.LastSeenMessageList;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import org.jspecify.annotations.Nullable;
import java.time.Instant;

public record ChatMessageC2SPacket(String chatMessage, Instant timestamp, long salt, MessageSignatureData signature, LastSeenMessageList.Acknowledgment acknowledgment) implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ChatMessageC2SPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ChatMessageC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
}
