package net.minecraft.util.math.random;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;
import com.google.common.primitives.Longs;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicLong;

public final class RandomSeed {
	public static long GOLDEN_RATIO_64;
	public static long SILVER_RATIO_64;
	private static HashFunction MD5_HASH;
	private static AtomicLong SEED_UNIQUIFIER;
	public static long mixStafford13(long seed) { throw new UnsupportedOperationException(); }
	public static XoroshiroSeed createUnmixedXoroshiroSeed(long seed) { throw new UnsupportedOperationException(); }
	public static XoroshiroSeed createXoroshiroSeed(long seed) { throw new UnsupportedOperationException(); }
	public static XoroshiroSeed createXoroshiroSeed(String seed) { throw new UnsupportedOperationException(); }
	public static long getSeed() { throw new UnsupportedOperationException(); }
	public record XoroshiroSeed(long seedLo, long seedHi) {
		public XoroshiroSeed split(long lo, long hi) { throw new UnsupportedOperationException(); }
		public XoroshiroSeed split(XoroshiroSeed seed) { throw new UnsupportedOperationException(); }
		public XoroshiroSeed mix() { throw new UnsupportedOperationException(); }
	}
}
