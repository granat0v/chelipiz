package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.List;
import java.util.stream.Stream;

public class RandomFeatureConfig implements FeatureConfig {
	public static Codec<RandomFeatureConfig> CODEC;
	public List<RandomFeatureEntry> features;
	public RegistryEntry<PlacedFeature> defaultFeature;
	public RandomFeatureConfig(List<RandomFeatureEntry> features, RegistryEntry<PlacedFeature> defaultFeature) { throw new UnsupportedOperationException(); }
	public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() { throw new UnsupportedOperationException(); }
	public RandomFeatureConfig() {}
}
