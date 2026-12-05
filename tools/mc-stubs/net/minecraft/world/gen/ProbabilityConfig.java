package net.minecraft.world.gen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.gen.feature.FeatureConfig;

public class ProbabilityConfig implements FeatureConfig {
	public static Codec<ProbabilityConfig> CODEC;
	public float probability;
	public ProbabilityConfig(float probability) { throw new UnsupportedOperationException(); }
	public ProbabilityConfig() {}
}
