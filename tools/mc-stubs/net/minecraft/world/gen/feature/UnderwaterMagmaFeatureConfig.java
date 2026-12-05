package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class UnderwaterMagmaFeatureConfig implements FeatureConfig {
	public static Codec<UnderwaterMagmaFeatureConfig> CODEC;
	public int floorSearchRange;
	public int placementRadiusAroundFloor;
	public float placementProbabilityPerValidPosition;
	public UnderwaterMagmaFeatureConfig(int minDistanceBelowSurface, int floorSearchRange, float placementProbabilityPerValidPosition) { throw new UnsupportedOperationException(); }
	public UnderwaterMagmaFeatureConfig() {}
}
