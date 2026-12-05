package net.minecraft.network.message;

import com.google.common.primitives.Ints;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.encryption.SignatureUpdatable;
import net.minecraft.network.encryption.SignatureVerifier;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.security.SignatureException;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public record SignedMessage(MessageLink link, MessageSignatureData signature, MessageBody signedBody, Text unsignedContent, FilterMask filterMask) {
	public static MapCodec<SignedMessage> CODEC;
	private static UUID NIL_UUID;
	public static Duration SERVERBOUND_TIME_TO_LIVE;
	public static Duration CLIENTBOUND_TIME_TO_LIVE;
	public static SignedMessage ofUnsigned(String content) { throw new UnsupportedOperationException(); }
	public static SignedMessage ofUnsigned(UUID sender, String content) { throw new UnsupportedOperationException(); }
	public SignedMessage withUnsignedContent(Text newUnsignedContent) { throw new UnsupportedOperationException(); }
	public SignedMessage withoutUnsigned() { throw new UnsupportedOperationException(); }
	public SignedMessage withFilterMask(FilterMask newFilterMask) { throw new UnsupportedOperationException(); }
	public SignedMessage withFilterMaskEnabled(boolean enabled) { throw new UnsupportedOperationException(); }
	public SignedMessage stripSignature() { throw new UnsupportedOperationException(); }
	public static void update(SignatureUpdatable.SignatureUpdater updater, MessageLink link, MessageBody body) throws SignatureException { throw new UnsupportedOperationException(); }
	public boolean verify(SignatureVerifier verifier) { throw new UnsupportedOperationException(); }
	public String getSignedContent() { throw new UnsupportedOperationException(); }
	public Text getContent() { throw new UnsupportedOperationException(); }
	public Instant getTimestamp() { throw new UnsupportedOperationException(); }
	public long getSalt() { throw new UnsupportedOperationException(); }
	public boolean isExpiredOnServer(Instant currentTime) { throw new UnsupportedOperationException(); }
	public boolean isExpiredOnClient(Instant currentTime) { throw new UnsupportedOperationException(); }
	public UUID getSender() { throw new UnsupportedOperationException(); }
	public boolean isSenderMissing() { throw new UnsupportedOperationException(); }
	public boolean hasSignature() { throw new UnsupportedOperationException(); }
	public boolean canVerifyFrom(UUID sender) { throw new UnsupportedOperationException(); }
	public boolean isFullyFiltered() { throw new UnsupportedOperationException(); }
	public static String toString(SignedMessage message) { throw new UnsupportedOperationException(); }
}
