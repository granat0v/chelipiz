package net.minecraft.network.message;

import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.encryption.SignatureUpdatable;
import net.minecraft.util.dynamic.Codecs;
import java.nio.charset.StandardCharsets;
import java.security.SignatureException;
import java.time.Instant;
import java.util.Optional;

public record MessageBody(String content, Instant timestamp, long salt, LastSeenMessageList lastSeenMessages) {
	private static int MAX_CONTENT_LENGTH;
	public static MapCodec<MessageBody> CODEC;
	public static MessageBody ofUnsigned(String content) { throw new UnsupportedOperationException(); }
	public void update(SignatureUpdatable.SignatureUpdater updater) throws SignatureException { throw new UnsupportedOperationException(); }
	public MessageBody.Serialized toSerialized(MessageSignatureStorage storage) { throw new UnsupportedOperationException(); }
	public record Serialized(String content, Instant timestamp, long salt, LastSeenMessageList.Indexed lastSeen) {
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public Optional<MessageBody> toBody(MessageSignatureStorage storage) { throw new UnsupportedOperationException(); }
	}
}
