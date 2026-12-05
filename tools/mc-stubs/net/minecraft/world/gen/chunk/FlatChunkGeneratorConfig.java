package net.minecraft.world.gen.chunk;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.structure.StructureSet;
import net.minecraft.structure.StructureSetKeys;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.GenerationSettings;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.*;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class FlatChunkGeneratorConfig {
	private static Logger LOGGER;
	public static Codec<FlatChunkGeneratorConfig> CODEC;
	private Optional<RegistryEntryList<StructureSet>> structureOverrides;
	private List<FlatChunkGeneratorLayer> layers;
	private RegistryEntry<Biome> biome;
	private List<BlockState> layerBlocks;
	private boolean hasNoTerrain;
	private boolean hasFeatures;
	private boolean hasLakes;
	private List<RegistryEntry<PlacedFeature>> features;
	private static DataResult<FlatChunkGeneratorConfig> checkHeight(FlatChunkGeneratorConfig config) { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorConfig(Optional<RegistryEntryList<StructureSet>> structureOverrides, List<FlatChunkGeneratorLayer> layers, boolean lakes, boolean features, Optional<RegistryEntry<Biome>> biome, RegistryEntry.Reference<Biome> fallback, RegistryEntry<PlacedFeature> undergroundLavaLakeFeature, RegistryEntry<PlacedFeature> surfaceLavaLakeFeature) { throw new UnsupportedOperationException(); }
	private static RegistryEntry<Biome> getBiome(Optional<? extends RegistryEntry<Biome>> biome, RegistryEntry<Biome> fallback) { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorConfig(Optional<RegistryEntryList<StructureSet>> structureOverrides, RegistryEntry<Biome> biome, List<RegistryEntry<PlacedFeature>> features) { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorConfig with(List<FlatChunkGeneratorLayer> layers, Optional<RegistryEntryList<StructureSet>> structureOverrides, RegistryEntry<Biome> biome) { throw new UnsupportedOperationException(); }
	public void enableFeatures() { throw new UnsupportedOperationException(); }
	public void enableLakes() { throw new UnsupportedOperationException(); }
	public GenerationSettings createGenerationSettings(RegistryEntry<Biome> biomeEntry) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntryList<StructureSet>> getStructureOverrides() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiome() { throw new UnsupportedOperationException(); }
	public List<FlatChunkGeneratorLayer> getLayers() { throw new UnsupportedOperationException(); }
	public List<BlockState> getLayerBlocks() { throw new UnsupportedOperationException(); }
	public void updateLayerBlocks() { throw new UnsupportedOperationException(); }
	public static FlatChunkGeneratorConfig getDefaultConfig(RegistryEntryLookup<Biome> biomeLookup, RegistryEntryLookup<StructureSet> structureSetLookup, RegistryEntryLookup<PlacedFeature> featureLookup) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<Biome> getPlains(RegistryEntryLookup<Biome> biomeLookup) { throw new UnsupportedOperationException(); }
	public static List<RegistryEntry<PlacedFeature>> getLavaLakes(RegistryEntryLookup<PlacedFeature> featureLookup) { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorConfig() {}
}
