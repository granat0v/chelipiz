package net.minecraft.registry;

import net.minecraft.block.entity.BannerPatterns;
import net.minecraft.block.jukebox.JukeboxSongs;
import net.minecraft.block.spawner.TrialSpawnerConfigs;
import net.minecraft.dialog.Dialogs;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.enchantment.provider.EnchantmentProviders;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.decoration.painting.PaintingVariants;
import net.minecraft.entity.mob.ZombieNautilusVariants;
import net.minecraft.entity.passive.*;
import net.minecraft.item.Instruments;
import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
import net.minecraft.item.equipment.trim.ArmorTrimPatterns;
import net.minecraft.network.message.MessageType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.structure.StructureSets;
import net.minecraft.structure.pool.StructurePools;
import net.minecraft.structure.processor.StructureProcessorLists;
import net.minecraft.test.TestEnvironments;
import net.minecraft.test.TestInstances;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.attribute.timeline.Timelines;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BuiltinBiomes;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.dimension.DimensionTypeRegistrar;
import net.minecraft.world.gen.FlatLevelGeneratorPresets;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.gen.carver.ConfiguredCarvers;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.densityfunction.DensityFunctions;
import net.minecraft.world.gen.feature.ConfiguredFeatures;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.noise.BuiltinNoiseParameters;
import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
import net.minecraft.world.gen.structure.Structures;
import java.util.List;

public class BuiltinRegistries {
	private static RegistryBuilder REGISTRY_BUILDER;
	private static void validate(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static void validate(RegistryEntryLookup<PlacedFeature> placedFeatureLookup, RegistryWrapper<Biome> biomeLookup) { throw new UnsupportedOperationException(); }
	private static boolean hasBiomePlacementModifier(PlacedFeature placedFeature) { throw new UnsupportedOperationException(); }
	public static RegistryWrapper.WrapperLookup createWrapperLookup() { throw new UnsupportedOperationException(); }
}
