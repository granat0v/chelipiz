package net.minecraft.world.gen.feature;

import net.minecraft.block.*;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.dynamic.Range;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.VerticalSurfaceType;
import net.minecraft.util.math.intprovider.*;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.world.gen.ProbabilityConfig;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.placementmodifier.BlockFilterPlacementModifier;
import net.minecraft.world.gen.stateprovider.*;
import java.util.List;

public class VegetationConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> BAMBOO_NO_PODZOL;
	public static RegistryKey<ConfiguredFeature<?, ?>> BAMBOO_SOME_PODZOL;
	public static RegistryKey<ConfiguredFeature<?, ?>> VINES;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_BROWN_MUSHROOM;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_RED_MUSHROOM;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_SUNFLOWER;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_PUMPKIN;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_BERRY_BUSH;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_TAIGA_GRASS;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_GRASS;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_GRASS_MEADOW;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_GRASS_JUNGLE;
	public static RegistryKey<ConfiguredFeature<?, ?>> SINGLE_PIECE_OF_GRASS;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_DEAD_BUSH;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_DRY_GRASS;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_MELON;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_WATERLILY;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_TALL_GRASS;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_LARGE_FERN;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_BUSH;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_LEAF_LITTER;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_FIREFLY_BUSH;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_CACTUS;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_SUGAR_CANE;
	public static RegistryKey<ConfiguredFeature<?, ?>> FLOWER_DEFAULT;
	public static RegistryKey<ConfiguredFeature<?, ?>> FLOWER_FLOWER_FOREST;
	public static RegistryKey<ConfiguredFeature<?, ?>> FLOWER_SWAMP;
	public static RegistryKey<ConfiguredFeature<?, ?>> FLOWER_PLAIN;
	public static RegistryKey<ConfiguredFeature<?, ?>> FLOWER_MEADOW;
	public static RegistryKey<ConfiguredFeature<?, ?>> FLOWER_CHERRY;
	public static RegistryKey<ConfiguredFeature<?, ?>> FLOWER_PALE_GARDEN;
	public static RegistryKey<ConfiguredFeature<?, ?>> WILDFLOWERS_BIRCH_FOREST;
	public static RegistryKey<ConfiguredFeature<?, ?>> WILDFLOWERS_MEADOW;
	public static RegistryKey<ConfiguredFeature<?, ?>> FOREST_FLOWERS;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_FOREST_FLOWERS;
	public static RegistryKey<ConfiguredFeature<?, ?>> DARK_FOREST_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_GARDEN_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_MOSS_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_MOSS_PATCH;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_MOSS_PATCH_BONEMEAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_FLOWER_FOREST;
	public static RegistryKey<ConfiguredFeature<?, ?>> MEADOW_TREES;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_TAIGA;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_BADLANDS;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_GROVE;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_SAVANNA;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_SNOWY;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_BIRCH;
	public static RegistryKey<ConfiguredFeature<?, ?>> BIRCH_TALL;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_WINDSWEPT_HILLS;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_WATER;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_BIRCH_AND_OAK;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_PLAINS;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_SPARSE_JUNGLE;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_OLD_GROWTH_SPRUCE_TAIGA;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_OLD_GROWTH_PINE_TAIGA;
	public static RegistryKey<ConfiguredFeature<?, ?>> TREES_JUNGLE;
	public static RegistryKey<ConfiguredFeature<?, ?>> BAMBOO_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> MUSHROOM_ISLAND_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> MANGROVE_VEGETATION;
	private static float FALLEN_TREE_RARITY;
	private static RandomPatchFeatureConfig createRandomPatchFeatureConfig(BlockStateProvider block, int tries) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
	private static Pool.Builder<BlockState> flowerbed(Block flowerbed) { throw new UnsupportedOperationException(); }
	public static Pool.Builder<BlockState> leafLitter(int min, int max) { throw new UnsupportedOperationException(); }
	private static Pool.Builder<BlockState> segmentedBlock(Block block, int min, int max, IntProperty amountProperty, EnumProperty<Direction> facingProperty) { throw new UnsupportedOperationException(); }
	public static BlockFilterPlacementModifier wouldSurviveNearWaterModifier(Block block) { throw new UnsupportedOperationException(); }
}
