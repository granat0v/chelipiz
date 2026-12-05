package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.floatprovider.FloatProvider;
import net.minecraft.util.math.intprovider.IntProvider;

public class LargeDripstoneFeatureConfig implements FeatureConfig {
	public static Codec<LargeDripstoneFeatureConfig> CODEC;
	public int floorToCeilingSearchRange;
	public IntProvider columnRadius;
	public FloatProvider heightScale;
	public float maxColumnRadiusToCaveHeightRatio;
	public FloatProvider stalactiteBluntness;
	public FloatProvider stalagmiteBluntness;
	public FloatProvider windSpeed;
	public int minRadiusForWind;
	public float minBluntnessForWind;
	public LargeDripstoneFeatureConfig(int floorToCeilingSearchRange, IntProvider columnRadius, FloatProvider heightScale, float maxColumnRadiusToCaveHeightRatio, FloatProvider stalactiteBluntness, FloatProvider stalagmiteBluntness, FloatProvider windSpeed, int minRadiusForWind, float minBluntnessForWind) { throw new UnsupportedOperationException(); }
	public LargeDripstoneFeatureConfig() {}
}
