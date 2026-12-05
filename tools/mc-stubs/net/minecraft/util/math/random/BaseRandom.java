package net.minecraft.util.math.random;

public interface BaseRandom extends Random {
	public static final float FLOAT_MULTIPLIER = 0f;
	public static final double DOUBLE_MULTIPLIER = 0d;
	int next(int bits);
	default int nextInt() { throw new UnsupportedOperationException(); }
	default int nextInt(int bound) { throw new UnsupportedOperationException(); }
	default long nextLong() { throw new UnsupportedOperationException(); }
	default boolean nextBoolean() { throw new UnsupportedOperationException(); }
	default float nextFloat() { throw new UnsupportedOperationException(); }
	default double nextDouble() { throw new UnsupportedOperationException(); }
}
