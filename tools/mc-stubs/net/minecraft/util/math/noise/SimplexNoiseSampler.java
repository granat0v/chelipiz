package net.minecraft.util.math.noise;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class SimplexNoiseSampler {
	protected static int[][] GRADIENTS;
	private static double SQRT_3;
	private static double SKEW_FACTOR_2D;
	private static double UNSKEW_FACTOR_2D;
	private static double SKEW_FACTOR_3D;
	private static double UNSKEW_FACTOR_3D;
	private int[] permutation;
	public double originX;
	public double originY;
	public double originZ;
	public SimplexNoiseSampler(Random random) { throw new UnsupportedOperationException(); }
	private int map(int input) { throw new UnsupportedOperationException(); }
	protected static double dot(int[] gradient, double x, double y, double z) { throw new UnsupportedOperationException(); }
	private double grad(int hash, double x, double y, double z, double distance) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public SimplexNoiseSampler() {}
}
