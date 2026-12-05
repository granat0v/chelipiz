package net.minecraft.util.math.random;

public class LocalRandom implements BaseRandom {
	private static int INT_BITS;
	private static long SEED_MASK;
	private static long MULTIPLIER;
	private static long INCREMENT;
	private long seed;
	private GaussianGenerator gaussianGenerator;
	public LocalRandom(long seed) { throw new UnsupportedOperationException(); }
	public Random split() { throw new UnsupportedOperationException(); }
	public RandomSplitter nextSplitter() { throw new UnsupportedOperationException(); }
	public void setSeed(long seed) { throw new UnsupportedOperationException(); }
	public int next(int bits) { throw new UnsupportedOperationException(); }
	public double nextGaussian() { throw new UnsupportedOperationException(); }
	public LocalRandom() {}
}
