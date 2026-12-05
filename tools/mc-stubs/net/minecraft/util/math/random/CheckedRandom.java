package net.minecraft.util.math.random;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.thread.LockHelper;
import java.util.concurrent.atomic.AtomicLong;

public class CheckedRandom implements BaseRandom {
	private static int INT_BITS;
	private static long SEED_MASK;
	private static long MULTIPLIER;
	private static long INCREMENT;
	private AtomicLong seed;
	private GaussianGenerator gaussianGenerator;
	public CheckedRandom(long seed) { throw new UnsupportedOperationException(); }
	public Random split() { throw new UnsupportedOperationException(); }
	public RandomSplitter nextSplitter() { throw new UnsupportedOperationException(); }
	public void setSeed(long seed) { throw new UnsupportedOperationException(); }
	public int next(int bits) { throw new UnsupportedOperationException(); }
	public double nextGaussian() { throw new UnsupportedOperationException(); }
	public static class Splitter implements RandomSplitter {
		private long seed;
		public Splitter(long seed) { throw new UnsupportedOperationException(); }
		public Random split(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public Random split(String key) { throw new UnsupportedOperationException(); }
		public Random split(long key) { throw new UnsupportedOperationException(); }
		public void addDebugInfo(StringBuilder info) { throw new UnsupportedOperationException(); }
		public Splitter() {}
	}
	public CheckedRandom() {}
}
