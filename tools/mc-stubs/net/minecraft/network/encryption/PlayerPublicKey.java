package net.minecraft.network.encryption;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;
import net.minecraft.util.TextifiedException;
import net.minecraft.util.dynamic.Codecs;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.PublicKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.UUID;

public record PlayerPublicKey(PlayerPublicKey.PublicKeyData data) {
	public static Text EXPIRED_PUBLIC_KEY_TEXT;
	private static Text INVALID_PUBLIC_KEY_SIGNATURE_TEXT;
	public static Duration EXPIRATION_GRACE_PERIOD;
	public static Codec<PlayerPublicKey> CODEC;
	public static PlayerPublicKey verifyAndDecode(SignatureVerifier servicesSignatureVerifier, UUID playerUuid, PlayerPublicKey.PublicKeyData publicKeyData) throws PlayerPublicKey.PublicKeyException { throw new UnsupportedOperationException(); }
	public SignatureVerifier createSignatureInstance() { throw new UnsupportedOperationException(); }
	public record PublicKeyData(Instant expiresAt, PublicKey key, byte keySignature) {
		private static int KEY_SIGNATURE_MAX_SIZE;
		private static int UUID_BYTES;
		private static int EPOCH_MILLIS_BYTES;
		private static int HEADER_SIZE;
		public static Codec<PlayerPublicKey.PublicKeyData> CODEC;
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		boolean verifyKey(SignatureVerifier servicesSignatureVerifier, UUID playerUuid) { throw new UnsupportedOperationException(); }
		private byte[] toSerializedString(UUID playerUuid) { throw new UnsupportedOperationException(); }
		public boolean isExpired() { throw new UnsupportedOperationException(); }
		public boolean isExpired(Duration gracePeriod) { throw new UnsupportedOperationException(); }
		public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	}
	public static class PublicKeyException extends TextifiedException {
		public PublicKeyException(Text text) { throw new UnsupportedOperationException(); }
		public PublicKeyException() {}
	}
}
