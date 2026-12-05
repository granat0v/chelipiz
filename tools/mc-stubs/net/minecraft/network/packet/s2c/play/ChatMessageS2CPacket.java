package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.message.FilterMask;
import net.minecraft.network.message.MessageBody;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public record ChatMessageS2CPacket(int globalIndex, UUID sender, int index, MessageSignatureData signature, MessageBody.Serialized body, Text unsignedContent, FilterMask filterMask, MessageType.Parameters serializedParameters) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, ChatMessageS2CPacket> CODEC;
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ChatMessageS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean isWritingErrorSkippable() { throw new UnsupportedOperationException(); }
}
