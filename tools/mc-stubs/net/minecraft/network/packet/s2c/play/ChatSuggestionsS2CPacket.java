package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import java.util.List;

public record ChatSuggestionsS2CPacket(ChatSuggestionsS2CPacket.Action action, List<String> entries) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ChatSuggestionsS2CPacket> CODEC;
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ChatSuggestionsS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public static enum Action {
		ADD, REMOVE, SET;
	}
}
