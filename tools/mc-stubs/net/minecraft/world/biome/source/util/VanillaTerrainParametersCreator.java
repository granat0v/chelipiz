package net.minecraft.world.biome.source.util;

import net.minecraft.util.function.ToFloatFunction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Spline;
import net.minecraft.world.gen.densityfunction.DensityFunctions;

public class VanillaTerrainParametersCreator {
	private static float EROSION_THRESHOLD_1;
	private static float EROSION_THRESHOLD_2;
	private static float EROSION_THRESHOLD_3;
	private static float EROSION_THRESHOLD_4;
	private static float OFFSET_SCALE_FACTOR;
	private static float OFFSET_COMPRESS_FACTOR;
	private static float OFFSET_MIN_CLAMP;
	private static ToFloatFunction<Float> IDENTITY;
	private static ToFloatFunction<Float> OFFSET_AMPLIFIER;
	private static ToFloatFunction<Float> FACTOR_AMPLIFIER;
	private static ToFloatFunction<Float> JAGGEDNESS_AMPLIFIER;
	public static <C, I extends ToFloatFunction<C>>Spline<C, I> createOffsetSpline(I continents, I erosion, I ridgesFolded, boolean amplified) { throw new UnsupportedOperationException(); }
	public static <C, I extends ToFloatFunction<C>>Spline<C, I> createFactorSpline(I continents, I erosion, I ridges, I ridgesFolded, boolean amplified) { throw new UnsupportedOperationException(); }
	public static <C, I extends ToFloatFunction<C>>Spline<C, I> createJaggednessSpline(I continents, I erosion, I ridges, I ridgesFolded, boolean amplified) { throw new UnsupportedOperationException(); }
	private static <C, I extends ToFloatFunction<C>>Spline<C, I> createErosionRidgesSpline(I erosion, I ridges, I ridgesFolded, float highRidgeScale, float midRidgeScale, float highJaggedness, float midJaggedness, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
	private static <C, I extends ToFloatFunction<C>>Spline<C, I> createRidgesFoldedSpline(I ridges, I ridgesFolded, float highScale, float midScale, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
	private static <C, I extends ToFloatFunction<C>>Spline<C, I> createRidgesSpline(I ridges, float scale, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
	private static <C, I extends ToFloatFunction<C>>Spline<C, I> createContinentalOffsetSplineInner(I erosion, I ridges, I ridgesFolded, float maxFactor, boolean includeHighlands, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
	private static float computeSlope(float fromValue, float toValue, float fromPos, float toPos) { throw new UnsupportedOperationException(); }
	private static <C, I extends ToFloatFunction<C>>Spline<C, I> createRidgesFoldedOffsetSpline(I ridgesFolded, float continentalness, boolean preferHighValues, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
	private static float getOffsetValue(float ridgePos, float continentalness, float ridgeThreshold) { throw new UnsupportedOperationException(); }
	private static float computeJaggednessThreshold(float continentalness) { throw new UnsupportedOperationException(); }
	public static <C, I extends ToFloatFunction<C>>Spline<C, I> createContinentalOffsetSpline(I erosion, I ridgesFolded, float continentalness, float nearCoastOffset, float coastOffset, float inlandOffset, float farInlandOffset, float deepInlandOffset, boolean includeMountains, boolean preferHighRidges, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
	private static <C, I extends ToFloatFunction<C>>Spline<C, I> createRidgesOffsetSpline(I ridgesFolded, float baseOffset, float nearPeakOffset, float peakOffset, float valleyOffset, float deepValleyOffset, float minSlope, ToFloatFunction<Float> amplifier) { throw new UnsupportedOperationException(); }
}
