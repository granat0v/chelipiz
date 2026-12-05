package net.minecraft.util.math.random;

import io.netty.util.internal.ThreadLocalRandom;

public interface Random {
	public static final double GOLDEN_RATIO = 0d;
	static Random create() { throw new UnsupportedOperationException(); }
	static Random createThreadSafe() { throw new UnsupportedOperationException(); }
	static Random create(long seed) { throw new UnsupportedOperationException(); }
	static Random createLocal() { throw new UnsupportedOperationException(); }
	Random split();
	RandomSplitter nextSplitter();
	void setSeed(long seed);
	int nextInt();
	int nextInt(int bound);
	default int nextBetween(int min, int max) { throw new UnsupportedOperationException(); }
	long nextLong();
	boolean nextBoolean();
	float nextFloat();
	double nextDouble();
	double nextGaussian();
	default double nextTriangular(double mode, double deviation) { throw new UnsupportedOperationException(); }
	default float nextTriangular(float mode, float deviation) { throw new UnsupportedOperationException(); }
	default void skip(int count) { throw new UnsupportedOperationException(); }
	default int nextBetweenExclusive(int min, int max) { throw new UnsupportedOperationException(); }
}
