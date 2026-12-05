package net.minecraft.world.dimension;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.world.World;
import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.biome.source.TheEndBiomeSource;
import net.minecraft.world.gen.chunk.*;
import net.minecraft.world.level.LevelProperties;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record DimensionOptionsRegistryHolder(Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensions) {
	public static MapCodec<DimensionOptionsRegistryHolder> CODEC;
	private static Set<RegistryKey<DimensionOptions>> VANILLA_KEYS;
	private static int VANILLA_KEY_COUNT;
	public static Stream<RegistryKey<DimensionOptions>> streamAll(Stream<RegistryKey<DimensionOptions>> otherKeys) { throw new UnsupportedOperationException(); }
	public DimensionOptionsRegistryHolder with(RegistryWrapper.WrapperLookup registries, ChunkGenerator chunkGenerator) { throw new UnsupportedOperationException(); }
	public static Map<RegistryKey<DimensionOptions>, DimensionOptions> createRegistry(RegistryWrapper<DimensionType> dimensionTypeRegistry, Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensionOptions, ChunkGenerator chunkGenerator) { throw new UnsupportedOperationException(); }
	public static Map<RegistryKey<DimensionOptions>, DimensionOptions> createRegistry(Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensionOptions, RegistryEntry<DimensionType> overworld, ChunkGenerator chunkGenerator) { throw new UnsupportedOperationException(); }
	public ChunkGenerator getChunkGenerator() { throw new UnsupportedOperationException(); }
	public Optional<DimensionOptions> getOrEmpty(RegistryKey<DimensionOptions> key) { throw new UnsupportedOperationException(); }
	public ImmutableSet<RegistryKey<World>> getWorldKeys() { throw new UnsupportedOperationException(); }
	public boolean isDebug() { throw new UnsupportedOperationException(); }
	private static LevelProperties.SpecialProperty getSpecialProperty(Registry<DimensionOptions> dimensionOptionsRegistry) { throw new UnsupportedOperationException(); }
	static Lifecycle getLifecycle(RegistryKey<DimensionOptions> key, DimensionOptions dimensionOptions) { throw new UnsupportedOperationException(); }
	private static boolean isVanilla(RegistryKey<DimensionOptions> key, DimensionOptions dimensionOptions) { throw new UnsupportedOperationException(); }
	private static boolean isOverworldVanilla(DimensionOptions dimensionOptions) { throw new UnsupportedOperationException(); }
	private static boolean isNetherVanilla(DimensionOptions dimensionOptions) { throw new UnsupportedOperationException(); }
	private static boolean isTheEndVanilla(DimensionOptions dimensionOptions) { throw new UnsupportedOperationException(); }
	public DimensionsConfig toConfig(Registry<DimensionOptions> existingRegistry) { throw new UnsupportedOperationException(); }
	public record DimensionsConfig(Registry<DimensionOptions> dimensions, LevelProperties.SpecialProperty specialWorldProperty) {
		public Lifecycle getLifecycle() { throw new UnsupportedOperationException(); }
		public DynamicRegistryManager.Immutable toDynamicRegistryManager() { throw new UnsupportedOperationException(); }
	}
}
