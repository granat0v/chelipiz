package net.minecraft.client.session.report.log;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.message.MessageTrustStatus;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.UUID;

public interface ReceivedMessage extends ChatLogEntry {
	static ReceivedMessage.ChatMessage of(GameProfile gameProfile, SignedMessage message, MessageTrustStatus trustStatus) { throw new UnsupportedOperationException(); }
	static ReceivedMessage.GameMessage of(Text message, Instant timestamp) { throw new UnsupportedOperationException(); }
	Text getContent();
	default Text getNarration() { throw new UnsupportedOperationException(); }
	boolean isSentFrom(UUID uuid);
	public record ChatMessage(GameProfile profile, SignedMessage message, MessageTrustStatus trustStatus) implements ReceivedMessage {
		public static MapCodec<ReceivedMessage.ChatMessage> CHAT_MESSAGE_CODEC;
		private static DateTimeFormatter DATE_TIME_FORMATTER;
		public Text getContent() { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public Text getHeadingText() { throw new UnsupportedOperationException(); }
		private Text getFormattedTimestamp() { throw new UnsupportedOperationException(); }
		public boolean isSentFrom(UUID uuid) { throw new UnsupportedOperationException(); }
		public UUID getSenderUuid() { throw new UnsupportedOperationException(); }
		public ChatLogEntry.Type getType() { throw new UnsupportedOperationException(); }
	}
	public record GameMessage(Text message, Instant timestamp) implements ReceivedMessage {
		public static MapCodec<ReceivedMessage.GameMessage> GAME_MESSAGE_CODEC;
		public Text getContent() { throw new UnsupportedOperationException(); }
		public boolean isSentFrom(UUID uuid) { throw new UnsupportedOperationException(); }
		public ChatLogEntry.Type getType() { throw new UnsupportedOperationException(); }
	}
}
