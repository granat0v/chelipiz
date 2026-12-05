package net.minecraft.network.encryption;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.message.MessageChain;
import net.minecraft.network.message.MessageVerifier;
import java.time.Duration;
import java.util.UUID;

public record PublicPlayerSession(UUID sessionId, PlayerPublicKey publicKeyData) {
	public MessageVerifier createVerifier(Duration gracePeriod) { throw new UnsupportedOperationException(); }
	public MessageChain.Unpacker createUnpacker(UUID sender) { throw new UnsupportedOperationException(); }
	public PublicPlayerSession.Serialized toSerialized() { throw new UnsupportedOperationException(); }
	public boolean isKeyExpired() { throw new UnsupportedOperationException(); }
	public record Serialized(UUID sessionId, PlayerPublicKey.PublicKeyData publicKeyData) {
		public static PublicPlayerSession.Serialized fromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public static void write(PacketByteBuf buf, PublicPlayerSession.Serialized serialized) { throw new UnsupportedOperationException(); }
		public PublicPlayerSession toSession(GameProfile gameProfile, SignatureVerifier servicesSignatureVerifier) throws PlayerPublicKey.PublicKeyException { throw new UnsupportedOperationException(); }
	}
}
