package net.minecraft.network.encryption;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import java.security.PrivateKey;
import java.time.Instant;

public record PlayerKeyPair(PrivateKey privateKey, PlayerPublicKey publicKey, Instant refreshedAfter) {
	public static Codec<PlayerKeyPair> CODEC;
	public boolean needsRefreshing() { throw new UnsupportedOperationException(); }
}
