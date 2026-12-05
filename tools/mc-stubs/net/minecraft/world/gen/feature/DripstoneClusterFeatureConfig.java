package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.floatprovider.FloatProvider;
import net.minecraft.util.math.intprovider.IntProvider;

public class DripstoneClusterFeatureConfig implements FeatureConfig {
	public static Codec<DripstoneClusterFeatureConfig> CODEC;
	public int floorToCeilingSearchRange;
	public IntProvider height;
	public IntProvider radius;
	public int maxStalagmiteStalactiteHeightDiff;
	public int heightDeviation;
	public IntProvider dripstoneBlockLayerThickness;
	public FloatProvider density;
	public FloatProvider wetness;
	public float chanceOfDripstoneColumnAtMaxDistanceFromCenter;
	public int maxDistanceFromCenterAffectingChanceOfDripstoneColumn;
	public int maxDistanceFromCenterAffectingHeightBias;
	public DripstoneClusterFeatureConfig(int floorToCeilingSearchRange, IntProvider height, IntProvider radius, int maxStalagmiteStalactiteHeightDiff, int heightDeviation, IntProvider dripstoneBlockLayerThickness, FloatProvider density, FloatProvider wetness, float wetnessMean, int maxDistanceFromCenterAffectingChanceOfDripstoneColumn, int maxDistanceFromCenterAffectingHeightBias) { throw new UnsupportedOperationException(); }
	public DripstoneClusterFeatureConfig() {}
}
