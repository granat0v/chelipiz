package net.minecraft.world.gen;

import com.mojang.serialization.Codec;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.world.gen.feature.FeatureConfig;

public class CountConfig implements FeatureConfig {
	public static Codec<CountConfig> CODEC;
	private IntProvider count;
	public CountConfig(int count) { throw new UnsupportedOperationException(); }
	public CountConfig(IntProvider distribution) { throw new UnsupportedOperationException(); }
	public IntProvider getCount() { throw new UnsupportedOperationException(); }
	public CountConfig() {}
}
