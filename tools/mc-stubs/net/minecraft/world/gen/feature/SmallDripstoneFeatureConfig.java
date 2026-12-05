package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class SmallDripstoneFeatureConfig implements FeatureConfig {
	public static Codec<SmallDripstoneFeatureConfig> CODEC;
	public float chanceOfTallerDripstone;
	public float chanceOfDirectionalSpread;
	public float chanceOfSpreadRadius2;
	public float chanceOfSpreadRadius3;
	public SmallDripstoneFeatureConfig(float chanceOfTallerDripstone, float chanceOfDirectionalSpread, float chanceOfSpreadRadius2, float chanceOfSpreadRadius3) { throw new UnsupportedOperationException(); }
	public SmallDripstoneFeatureConfig() {}
}
