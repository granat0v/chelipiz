package net.minecraft.util.math;

public class WeightedInterpolation {
	private static int FIRST_SEGMENT_OFFSET;
	private static int NUM_SEGMENTS;
	private static double[] ENDPOINT_WEIGHTS;
	public static <V>void interpolate(Vec3d pos, WeightedInterpolation.PositionalFunction<V> f, WeightedInterpolation.Accumulator<V> accum) { throw new UnsupportedOperationException(); }
	public interface Accumulator<V> {
		void accumulate(double weight, V value);
	}
	public interface PositionalFunction<V> {
		V get(int x, int y, int z);
	}
}
