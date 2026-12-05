package net.minecraft.network.message;

import com.google.common.base.Preconditions;
import com.mojang.serialization.Codec;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.encryption.SignatureUpdatable;
import net.minecraft.network.encryption.SignatureVerifier;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Base64;
import java.util.Optional;

public record MessageSignatureData(byte data) {
	public static Codec<MessageSignatureData> CODEC;
	public static int SIZE;
	public static MessageSignatureData fromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static void write(PacketByteBuf buf, MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	public boolean verify(SignatureVerifier verifier, SignatureUpdatable updatable) { throw new UnsupportedOperationException(); }
	public ByteBuffer toByteBuffer() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static String toString(MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	public MessageSignatureData.Indexed pack(MessageSignatureStorage storage) { throw new UnsupportedOperationException(); }
	public int calculateChecksum() { throw new UnsupportedOperationException(); }
	public record Indexed(int id, MessageSignatureData fullSignature) {
		public static int MISSING_ID;
		public static MessageSignatureData.Indexed fromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public static void write(PacketByteBuf buf, MessageSignatureData.Indexed indexed) { throw new UnsupportedOperationException(); }
		public Optional<MessageSignatureData> getSignature(MessageSignatureStorage storage) { throw new UnsupportedOperationException(); }
	}
}
