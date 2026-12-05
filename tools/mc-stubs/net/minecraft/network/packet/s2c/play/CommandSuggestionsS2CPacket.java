package net.minecraft.network.packet.s2c.play;

import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestions;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import java.util.List;
import java.util.Optional;

public record CommandSuggestionsS2CPacket(int id, int start, int length, List<CommandSuggestionsS2CPacket.Suggestion> suggestions) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, CommandSuggestionsS2CPacket> CODEC;
	public PacketType<CommandSuggestionsS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Suggestions getSuggestions() { throw new UnsupportedOperationException(); }
	public record Suggestion(String text, Optional<Text> tooltip) {
		public static PacketCodec<RegistryByteBuf, CommandSuggestionsS2CPacket.Suggestion> CODEC;
	}
}
