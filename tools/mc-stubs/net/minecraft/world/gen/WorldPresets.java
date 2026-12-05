package net.minecraft.world.gen;

import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureSet;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.*;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import net.minecraft.world.gen.chunk.*;
import net.minecraft.world.gen.feature.PlacedFeature;
import java.util.Map;
import java.util.Optional;

public class WorldPresets {
	public static RegistryKey<WorldPreset> DEFAULT;
	public static RegistryKey<WorldPreset> FLAT;
	public static RegistryKey<WorldPreset> LARGE_BIOMES;
	public static RegistryKey<WorldPreset> AMPLIFIED;
	public static RegistryKey<WorldPreset> SINGLE_BIOME_SURFACE;
	public static RegistryKey<WorldPreset> DEBUG_ALL_BLOCK_STATES;
	public static void bootstrap(Registerable<WorldPreset> presetRegisterable) { throw new UnsupportedOperationException(); }
	private static RegistryKey<WorldPreset> of(String id) { throw new UnsupportedOperationException(); }
	public static Optional<RegistryKey<WorldPreset>> getWorldPreset(DimensionOptionsRegistryHolder registry) { throw new UnsupportedOperationException(); }
	public static DimensionOptionsRegistryHolder createDemoOptions(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static DimensionOptions getDefaultOverworldOptions(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static DimensionOptionsRegistryHolder createTestOptions(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	static class Registrar {
		private Registerable<WorldPreset> presetRegisterable;
		private RegistryEntryLookup<ChunkGeneratorSettings> chunkGeneratorSettingsLookup;
		private RegistryEntryLookup<Biome> biomeLookup;
		private RegistryEntryLookup<PlacedFeature> featureLookup;
		private RegistryEntryLookup<StructureSet> structureSetLookup;
		private RegistryEntryLookup<MultiNoiseBiomeSourceParameterList> multiNoisePresetLookup;
		private RegistryEntry<DimensionType> overworldDimensionType;
		private DimensionOptions netherDimensionOptions;
		private DimensionOptions endDimensionOptions;
		public Registrar(Registerable<WorldPreset> presetRegisterable) { throw new UnsupportedOperationException(); }
		private DimensionOptions createOverworldOptions(ChunkGenerator chunkGenerator) { throw new UnsupportedOperationException(); }
		private DimensionOptions createOverworldOptions(BiomeSource biomeSource, RegistryEntry<ChunkGeneratorSettings> settings) { throw new UnsupportedOperationException(); }
		private WorldPreset createPreset(DimensionOptions overworldOptions) { throw new UnsupportedOperationException(); }
		private void register(RegistryKey<WorldPreset> key, DimensionOptions overworldOptions) { throw new UnsupportedOperationException(); }
		private void bootstrapNoiseBiomeVariants(BiomeSource biomeSource) { throw new UnsupportedOperationException(); }
		public void bootstrap() { throw new UnsupportedOperationException(); }
		public Registrar() {}
	}
}
