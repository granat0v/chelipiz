package net.minecraft.world.gen.feature;

import net.minecraft.block.*;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.Properties;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.structure.processor.StructureProcessorLists;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.VerticalSurfaceType;
import net.minecraft.util.math.floatprovider.ClampedNormalFloatProvider;
import net.minecraft.util.math.floatprovider.UniformFloatProvider;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.intprovider.WeightedListIntProvider;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.placementmodifier.EnvironmentScanPlacementModifier;
import net.minecraft.world.gen.placementmodifier.RandomOffsetPlacementModifier;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.RandomizedIntBlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
import java.util.List;

public class UndergroundConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> MONSTER_ROOM;
	public static RegistryKey<ConfiguredFeature<?, ?>> FOSSIL_COAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> FOSSIL_DIAMONDS;
	public static RegistryKey<ConfiguredFeature<?, ?>> DRIPSTONE_CLUSTER;
	public static RegistryKey<ConfiguredFeature<?, ?>> LARGE_DRIPSTONE;
	public static RegistryKey<ConfiguredFeature<?, ?>> POINTED_DRIPSTONE;
	public static RegistryKey<ConfiguredFeature<?, ?>> UNDERWATER_MAGMA;
	public static RegistryKey<ConfiguredFeature<?, ?>> GLOW_LICHEN;
	public static RegistryKey<ConfiguredFeature<?, ?>> ROOTED_AZALEA_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> CAVE_VINE;
	public static RegistryKey<ConfiguredFeature<?, ?>> CAVE_VINE_IN_MOSS;
	public static RegistryKey<ConfiguredFeature<?, ?>> MOSS_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> MOSS_PATCH;
	public static RegistryKey<ConfiguredFeature<?, ?>> MOSS_PATCH_BONEMEAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> DRIPLEAF;
	public static RegistryKey<ConfiguredFeature<?, ?>> CLAY_WITH_DRIPLEAVES;
	public static RegistryKey<ConfiguredFeature<?, ?>> CLAY_POOL_WITH_DRIPLEAVES;
	public static RegistryKey<ConfiguredFeature<?, ?>> LUSH_CAVES_CLAY;
	public static RegistryKey<ConfiguredFeature<?, ?>> MOSS_PATCH_CEILING;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPORE_BLOSSOM;
	public static RegistryKey<ConfiguredFeature<?, ?>> AMETHYST_GEODE;
	public static RegistryKey<ConfiguredFeature<?, ?>> SCULK_PATCH_DEEP_DARK;
	public static RegistryKey<ConfiguredFeature<?, ?>> SCULK_PATCH_ANCIENT_CITY;
	public static RegistryKey<ConfiguredFeature<?, ?>> SCULK_VEIN;
	private static RegistryEntry<PlacedFeature> createBigDripleafFeature(Direction direction) { throw new UnsupportedOperationException(); }
	private static RegistryEntry<PlacedFeature> createSmallDripleafFeature() { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
