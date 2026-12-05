package net.minecraft.util.math.random;

import java.util.concurrent.atomic.AtomicLong;

public class ThreadSafeRandom implements BaseRandom {
	private static int INT_BITS;
	private static long SEED_MASK;
	private static long MULTIPLIER;
	private static long INCREMENT;
	private AtomicLong seed;
	private GaussianGenerator gaussianGenerator;
	public ThreadSafeRandom(long seed) { throw new UnsupportedOperationException(); }
	public Random split() { throw new UnsupportedOperationException(); }
	public RandomSplitter nextSplitter() { throw new UnsupportedOperationException(); }
	public void setSeed(long seed) { throw new UnsupportedOperationException(); }
	public int next(int bits) { throw new UnsupportedOperationException(); }
	public double nextGaussian() { throw new UnsupportedOperationException(); }
	public ThreadSafeRandom() {}
}
