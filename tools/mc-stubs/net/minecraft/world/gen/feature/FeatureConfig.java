package net.minecraft.world.gen.feature;

import java.util.stream.Stream;

public interface FeatureConfig {
	public static final DefaultFeatureConfig DEFAULT = null;
	default Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() { throw new UnsupportedOperationException(); }
}
