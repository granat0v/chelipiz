package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class NoOpFeature extends Feature<DefaultFeatureConfig> {
	public NoOpFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public NoOpFeature() {}
}
