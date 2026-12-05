package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.message.MessageType;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.List;
import java.util.function.IntFunction;

public record Decoration(String translationKey, List<Parameter> parameters, Style style) {
	public static Codec<Decoration> CODEC;
	public static PacketCodec<RegistryByteBuf, Decoration> PACKET_CODEC;
	public static Decoration ofChat(String translationKey) { throw new UnsupportedOperationException(); }
	public static Decoration ofIncomingMessage(String translationKey) { throw new UnsupportedOperationException(); }
	public static Decoration ofOutgoingMessage(String translationKey) { throw new UnsupportedOperationException(); }
	public static Decoration ofTeamMessage(String translationKey) { throw new UnsupportedOperationException(); }
	public Text apply(Text content, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	private Text[] collectArguments(Text content, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	enum Parameter implements StringIdentifiable {
		SENDER, TARGET, CONTENT;
		Parameter() {}
		private static IntFunction<Parameter> BY_ID;
		public static Codec<Parameter> CODEC;
		public static PacketCodec<ByteBuf, Parameter> PACKET_CODEC;
		private int id;
		private String name;
		private Selector selector;
		Parameter(int id, String name, Selector selector) { throw new UnsupportedOperationException(); }
		public Text apply(Text content, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		interface Selector {
			Text select(Text content, MessageType.Parameters params);
		}
	}
}
