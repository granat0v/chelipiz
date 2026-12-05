package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.dynamic.Codecs;
import java.util.stream.Stream;

public class SimpleRandomFeatureConfig implements FeatureConfig {
	public static Codec<SimpleRandomFeatureConfig> CODEC;
	public RegistryEntryList<PlacedFeature> features;
	public SimpleRandomFeatureConfig(RegistryEntryList<PlacedFeature> features) { throw new UnsupportedOperationException(); }
	public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() { throw new UnsupportedOperationException(); }
	public SimpleRandomFeatureConfig() {}
}
