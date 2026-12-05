package net.minecraft.world.gen;

import com.google.common.collect.ImmutableSet;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.structure.StructureSet;
import net.minecraft.structure.StructureSetKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
import net.minecraft.world.gen.chunk.FlatChunkGeneratorLayer;
import net.minecraft.world.gen.feature.PlacedFeature;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class FlatLevelGeneratorPresets {
	public static RegistryKey<FlatLevelGeneratorPreset> CLASSIC_FLAT;
	public static RegistryKey<FlatLevelGeneratorPreset> TUNNELERS_DREAM;
	public static RegistryKey<FlatLevelGeneratorPreset> WATER_WORLD;
	public static RegistryKey<FlatLevelGeneratorPreset> OVERWORLD;
	public static RegistryKey<FlatLevelGeneratorPreset> SNOWY_KINGDOM;
	public static RegistryKey<FlatLevelGeneratorPreset> BOTTOMLESS_PIT;
	public static RegistryKey<FlatLevelGeneratorPreset> DESERT;
	public static RegistryKey<FlatLevelGeneratorPreset> REDSTONE_READY;
	public static RegistryKey<FlatLevelGeneratorPreset> THE_VOID;
	public static void bootstrap(Registerable<FlatLevelGeneratorPreset> presetRegisterable) { throw new UnsupportedOperationException(); }
	private static RegistryKey<FlatLevelGeneratorPreset> of(String id) { throw new UnsupportedOperationException(); }
	static class Registrar {
		private Registerable<FlatLevelGeneratorPreset> presetRegisterable;
		public Registrar(Registerable<FlatLevelGeneratorPreset> presetRegisterable) { throw new UnsupportedOperationException(); }
		private void createAndRegister(RegistryKey<FlatLevelGeneratorPreset> registryKey, ItemConvertible icon, RegistryKey<Biome> biome, Set<RegistryKey<StructureSet>> structureSetKeys, boolean hasFeatures, boolean hasLakes, FlatChunkGeneratorLayer... layers) { throw new UnsupportedOperationException(); }
		public void bootstrap() { throw new UnsupportedOperationException(); }
		public Registrar() {}
	}
}
