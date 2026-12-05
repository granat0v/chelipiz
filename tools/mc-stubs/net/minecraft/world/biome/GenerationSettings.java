package net.minecraft.world.biome;

import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.Util;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.PlacedFeature;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class GenerationSettings {
	private static Logger LOGGER;
	public static GenerationSettings INSTANCE;
	public static MapCodec<GenerationSettings> CODEC;
	private RegistryEntryList<ConfiguredCarver<?>> carvers;
	private List<RegistryEntryList<PlacedFeature>> features;
	private Supplier<List<ConfiguredFeature<?, ?>>> flowerFeatures;
	private Supplier<Set<PlacedFeature>> allowedFeatures;
	public GenerationSettings(RegistryEntryList<ConfiguredCarver<?>> carvers, List<RegistryEntryList<PlacedFeature>> features) { throw new UnsupportedOperationException(); }
	public Iterable<RegistryEntry<ConfiguredCarver<?>>> getCarversForStep() { throw new UnsupportedOperationException(); }
	public List<ConfiguredFeature<?, ?>> getFlowerFeatures() { throw new UnsupportedOperationException(); }
	public List<RegistryEntryList<PlacedFeature>> getFeatures() { throw new UnsupportedOperationException(); }
	public boolean isFeatureAllowed(PlacedFeature feature) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private List<RegistryEntry<ConfiguredCarver<?>>> carverStepsToCarvers;
		private List<List<RegistryEntry<PlacedFeature>>> indexedFeaturesList;
		public GenerationSettings.Builder feature(GenerationStep.Feature featureStep, RegistryEntry<PlacedFeature> featureEntry) { throw new UnsupportedOperationException(); }
		public GenerationSettings.Builder addFeature(int ordinal, RegistryEntry<PlacedFeature> featureEntry) { throw new UnsupportedOperationException(); }
		public GenerationSettings.Builder carver(RegistryEntry<ConfiguredCarver<?>> carverEntry) { throw new UnsupportedOperationException(); }
		private void fillFeaturesList(int size) { throw new UnsupportedOperationException(); }
		public GenerationSettings build() { throw new UnsupportedOperationException(); }
	}
	public static class LookupBackedBuilder extends GenerationSettings.Builder {
		private RegistryEntryLookup<PlacedFeature> placedFeatureLookup;
		private RegistryEntryLookup<ConfiguredCarver<?>> configuredCarverLookup;
		public LookupBackedBuilder(RegistryEntryLookup<PlacedFeature> placedFeatureLookup, RegistryEntryLookup<ConfiguredCarver<?>> configuredCarverLookup) { throw new UnsupportedOperationException(); }
		public GenerationSettings.LookupBackedBuilder feature(GenerationStep.Feature featureStep, RegistryKey<PlacedFeature> featureKey) { throw new UnsupportedOperationException(); }
		public GenerationSettings.LookupBackedBuilder carver(RegistryKey<ConfiguredCarver<?>> carverKey) { throw new UnsupportedOperationException(); }
		public LookupBackedBuilder() {}
	}
	public GenerationSettings() {}
}
