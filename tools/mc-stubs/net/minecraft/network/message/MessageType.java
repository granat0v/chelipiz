package net.minecraft.network.message;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Decoration;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;
import java.util.Optional;

public record MessageType(Decoration chat, Decoration narration) {
	public static Codec<MessageType> CODEC;
	public static PacketCodec<RegistryByteBuf, MessageType> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<MessageType>> ENTRY_PACKET_CODEC;
	public static Decoration CHAT_TEXT_DECORATION;
	public static RegistryKey<MessageType> CHAT;
	public static RegistryKey<MessageType> SAY_COMMAND;
	public static RegistryKey<MessageType> MSG_COMMAND_INCOMING;
	public static RegistryKey<MessageType> MSG_COMMAND_OUTGOING;
	public static RegistryKey<MessageType> TEAM_MSG_COMMAND_INCOMING;
	public static RegistryKey<MessageType> TEAM_MSG_COMMAND_OUTGOING;
	public static RegistryKey<MessageType> EMOTE_COMMAND;
	private static RegistryKey<MessageType> register(String id) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<MessageType> registerable) { throw new UnsupportedOperationException(); }
	public static MessageType.Parameters params(RegistryKey<MessageType> typeKey, Entity entity) { throw new UnsupportedOperationException(); }
	public static MessageType.Parameters params(RegistryKey<MessageType> typeKey, ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public static MessageType.Parameters params(RegistryKey<MessageType> typeKey, DynamicRegistryManager registryManager, Text name) { throw new UnsupportedOperationException(); }
	public record Parameters(RegistryEntry<MessageType> type, Text name, Optional<Text> targetName) {
		public static PacketCodec<RegistryByteBuf, MessageType.Parameters> CODEC;
		public Text applyChatDecoration(Text content) { throw new UnsupportedOperationException(); }
		public Text applyNarrationDecoration(Text content) { throw new UnsupportedOperationException(); }
		public MessageType.Parameters withTargetName(Text targetName) { throw new UnsupportedOperationException(); }
	}
}
