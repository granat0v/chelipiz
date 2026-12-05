package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.stream.Stream;

public class RandomBooleanFeatureConfig implements FeatureConfig {
	public static Codec<RandomBooleanFeatureConfig> CODEC;
	public RegistryEntry<PlacedFeature> featureTrue;
	public RegistryEntry<PlacedFeature> featureFalse;
	public RandomBooleanFeatureConfig(RegistryEntry<PlacedFeature> featureTrue, RegistryEntry<PlacedFeature> featureFalse) { throw new UnsupportedOperationException(); }
	public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() { throw new UnsupportedOperationException(); }
	public RandomBooleanFeatureConfig() {}
}
