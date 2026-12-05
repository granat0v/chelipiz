package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.intprovider.IntProvider;

public class BasaltColumnsFeatureConfig implements FeatureConfig {
	public static Codec<BasaltColumnsFeatureConfig> CODEC;
	private IntProvider reach;
	private IntProvider height;
	public BasaltColumnsFeatureConfig(IntProvider reach, IntProvider height) { throw new UnsupportedOperationException(); }
	public IntProvider getReach() { throw new UnsupportedOperationException(); }
	public IntProvider getHeight() { throw new UnsupportedOperationException(); }
	public BasaltColumnsFeatureConfig() {}
}
