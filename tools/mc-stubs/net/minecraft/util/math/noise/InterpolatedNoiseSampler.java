package net.minecraft.util.math.noise;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.CodecHolder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.Xoroshiro128PlusPlusRandom;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import java.util.Locale;
import java.util.stream.IntStream;

public class InterpolatedNoiseSampler implements DensityFunction.Base {
	private static double PERLIN_SCALE;
	private static Codec<Double> SCALE_AND_FACTOR_RANGE;
	private static MapCodec<InterpolatedNoiseSampler> MAP_CODEC;
	public static CodecHolder<InterpolatedNoiseSampler> CODEC;
	private OctavePerlinNoiseSampler lowerInterpolatedNoise;
	private OctavePerlinNoiseSampler upperInterpolatedNoise;
	private OctavePerlinNoiseSampler interpolationNoise;
	private double scaledXzScale;
	private double scaledYScale;
	private double xzFactor;
	private double yFactor;
	private double smearScaleMultiplier;
	private double maxValue;
	private double xzScale;
	private double yScale;
	public static InterpolatedNoiseSampler createBase3dNoiseFunction(double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier) { throw new UnsupportedOperationException(); }
	public InterpolatedNoiseSampler(OctavePerlinNoiseSampler lowerInterpolatedNoise, OctavePerlinNoiseSampler upperInterpolatedNoise, OctavePerlinNoiseSampler interpolationNoise, double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier) { throw new UnsupportedOperationException(); }
	public InterpolatedNoiseSampler(Random random, double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier) { throw new UnsupportedOperationException(); }
	public InterpolatedNoiseSampler copyWithRandom(Random random) { throw new UnsupportedOperationException(); }
	public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
	public double minValue() { throw new UnsupportedOperationException(); }
	public double maxValue() { throw new UnsupportedOperationException(); }
	public void addDebugInfo(StringBuilder info) { throw new UnsupportedOperationException(); }
	public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	public InterpolatedNoiseSampler() {}
}
