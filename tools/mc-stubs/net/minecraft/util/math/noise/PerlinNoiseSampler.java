package net.minecraft.util.math.noise;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.noise.NoiseHelper;

public final class PerlinNoiseSampler {
	private static float EPSILON;
	private byte[] permutation;
	public double originX;
	public double originY;
	public double originZ;
	public PerlinNoiseSampler(Random random) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public double sample(double x, double y, double z, double yScale, double yMax) { throw new UnsupportedOperationException(); }
	public double sampleDerivative(double x, double y, double z, double[] ds) { throw new UnsupportedOperationException(); }
	private static double grad(int hash, double x, double y, double z) { throw new UnsupportedOperationException(); }
	private int map(int input) { throw new UnsupportedOperationException(); }
	private double sample(int sectionX, int sectionY, int sectionZ, double localX, double localY, double localZ, double fadeLocalY) { throw new UnsupportedOperationException(); }
	private double sampleDerivative(int sectionX, int sectionY, int sectionZ, double localX, double localY, double localZ, double[] ds) { throw new UnsupportedOperationException(); }
	public void addDebugInfo(StringBuilder info) { throw new UnsupportedOperationException(); }
	public PerlinNoiseSampler() {}
}
