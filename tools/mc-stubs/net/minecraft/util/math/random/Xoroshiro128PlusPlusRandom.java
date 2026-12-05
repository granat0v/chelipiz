package net.minecraft.util.math.random;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import net.minecraft.util.math.MathHelper;

public class Xoroshiro128PlusPlusRandom implements Random {
	private static float FLOAT_MULTIPLIER;
	private static double DOUBLE_MULTIPLIER;
	public static Codec<Xoroshiro128PlusPlusRandom> CODEC;
	private Xoroshiro128PlusPlusRandomImpl implementation;
	private GaussianGenerator gaussianGenerator;
	public Xoroshiro128PlusPlusRandom(long seed) { throw new UnsupportedOperationException(); }
	public Xoroshiro128PlusPlusRandom(RandomSeed.XoroshiroSeed seed) { throw new UnsupportedOperationException(); }
	public Xoroshiro128PlusPlusRandom(long seedLo, long seedHi) { throw new UnsupportedOperationException(); }
	public Xoroshiro128PlusPlusRandom(Xoroshiro128PlusPlusRandomImpl implementation) { throw new UnsupportedOperationException(); }
	public Random split() { throw new UnsupportedOperationException(); }
	public RandomSplitter nextSplitter() { throw new UnsupportedOperationException(); }
	public void setSeed(long seed) { throw new UnsupportedOperationException(); }
	public int nextInt() { throw new UnsupportedOperationException(); }
	public int nextInt(int bound) { throw new UnsupportedOperationException(); }
	public long nextLong() { throw new UnsupportedOperationException(); }
	public boolean nextBoolean() { throw new UnsupportedOperationException(); }
	public float nextFloat() { throw new UnsupportedOperationException(); }
	public double nextDouble() { throw new UnsupportedOperationException(); }
	public double nextGaussian() { throw new UnsupportedOperationException(); }
	public void skip(int count) { throw new UnsupportedOperationException(); }
	private long next(int bits) { throw new UnsupportedOperationException(); }
	public static class Splitter implements RandomSplitter {
		private long seedLo;
		private long seedHi;
		public Splitter(long seedLo, long seedHi) { throw new UnsupportedOperationException(); }
		public Random split(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public Random split(String seed) { throw new UnsupportedOperationException(); }
		public Random split(long seed) { throw new UnsupportedOperationException(); }
		public void addDebugInfo(StringBuilder info) { throw new UnsupportedOperationException(); }
		public Splitter() {}
	}
	public Xoroshiro128PlusPlusRandom() {}
}
