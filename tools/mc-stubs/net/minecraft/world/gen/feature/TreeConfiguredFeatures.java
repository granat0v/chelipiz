package net.minecraft.world.gen.feature;

import com.google.common.collect.ImmutableList;
import net.minecraft.block.*;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.intprovider.WeightedListIntProvider;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.size.ThreeLayersFeatureSize;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.*;
import net.minecraft.world.gen.root.AboveRootPlacement;
import net.minecraft.world.gen.root.MangroveRootPlacement;
import net.minecraft.world.gen.root.MangroveRootPlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.RandomizedIntBlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
import net.minecraft.world.gen.treedecorator.*;
import net.minecraft.world.gen.trunk.*;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class TreeConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> CRIMSON_FUNGUS;
	public static RegistryKey<ConfiguredFeature<?, ?>> CRIMSON_FUNGUS_PLANTED;
	public static RegistryKey<ConfiguredFeature<?, ?>> WARPED_FUNGUS;
	public static RegistryKey<ConfiguredFeature<?, ?>> WARPED_FUNGUS_PLANTED;
	public static RegistryKey<ConfiguredFeature<?, ?>> HUGE_BROWN_MUSHROOM;
	public static RegistryKey<ConfiguredFeature<?, ?>> HUGE_RED_MUSHROOM;
	public static RegistryKey<ConfiguredFeature<?, ?>> OAK;
	public static RegistryKey<ConfiguredFeature<?, ?>> DARK_OAK;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_OAK;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_OAK_BONEMEAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> PALE_OAK_CREAKING;
	public static RegistryKey<ConfiguredFeature<?, ?>> BIRCH;
	public static RegistryKey<ConfiguredFeature<?, ?>> ACACIA;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPRUCE;
	public static RegistryKey<ConfiguredFeature<?, ?>> PINE;
	public static RegistryKey<ConfiguredFeature<?, ?>> JUNGLE_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK;
	public static RegistryKey<ConfiguredFeature<?, ?>> JUNGLE_TREE_NO_VINE;
	public static RegistryKey<ConfiguredFeature<?, ?>> MEGA_JUNGLE_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> MEGA_SPRUCE;
	public static RegistryKey<ConfiguredFeature<?, ?>> MEGA_PINE;
	public static RegistryKey<ConfiguredFeature<?, ?>> SUPER_BIRCH_BEES_0002;
	public static RegistryKey<ConfiguredFeature<?, ?>> SUPER_BIRCH_BEES;
	public static RegistryKey<ConfiguredFeature<?, ?>> SWAMP_OAK;
	public static RegistryKey<ConfiguredFeature<?, ?>> JUNGLE_BUSH;
	public static RegistryKey<ConfiguredFeature<?, ?>> AZALEA_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> MANGROVE;
	public static RegistryKey<ConfiguredFeature<?, ?>> TALL_MANGROVE;
	public static RegistryKey<ConfiguredFeature<?, ?>> CHERRY;
	public static RegistryKey<ConfiguredFeature<?, ?>> OAK_BEES_0002;
	public static RegistryKey<ConfiguredFeature<?, ?>> OAK_BEES_002;
	public static RegistryKey<ConfiguredFeature<?, ?>> OAK_BEES_005;
	public static RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_0002;
	public static RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_0002_LEAF_LITTER;
	public static RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_002;
	public static RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_005;
	public static RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES_0002;
	public static RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES_002;
	public static RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES_005;
	public static RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES;
	public static RegistryKey<ConfiguredFeature<?, ?>> CHERRY_BEES_005;
	public static RegistryKey<ConfiguredFeature<?, ?>> OAK_LEAF_LITTER;
	public static RegistryKey<ConfiguredFeature<?, ?>> DARK_OAK_LEAF_LITTER;
	public static RegistryKey<ConfiguredFeature<?, ?>> BIRCH_LEAF_LITTER;
	public static RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_LEAF_LITTER;
	public static RegistryKey<ConfiguredFeature<?, ?>> FALLEN_OAK_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> FALLEN_JUNGLE_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> FALLEN_SPRUCE_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> FALLEN_BIRCH_TREE;
	public static RegistryKey<ConfiguredFeature<?, ?>> FALLEN_SUPER_BIRCH_TREE;
	private static TreeFeatureConfig.Builder builder(Block log, Block leaves, int baseHeight, int firstRandomHeight, int secondRandomHeight, int radius) { throw new UnsupportedOperationException(); }
	private static TreeFeatureConfig.Builder oak() { throw new UnsupportedOperationException(); }
	private static TreeFeatureConfig.Builder darkOak() { throw new UnsupportedOperationException(); }
	private static FallenTreeFeatureConfig.Builder fallenOak() { throw new UnsupportedOperationException(); }
	private static FallenTreeFeatureConfig.Builder fallenBirch(int maxLength) { throw new UnsupportedOperationException(); }
	private static FallenTreeFeatureConfig.Builder fallenJungle() { throw new UnsupportedOperationException(); }
	private static FallenTreeFeatureConfig.Builder fallenSpruce() { throw new UnsupportedOperationException(); }
	private static FallenTreeFeatureConfig.Builder fallen(Block log, int minLength, int maxLength) { throw new UnsupportedOperationException(); }
	private static TreeFeatureConfig.Builder birch() { throw new UnsupportedOperationException(); }
	private static TreeFeatureConfig.Builder superBirch() { throw new UnsupportedOperationException(); }
	private static TreeFeatureConfig.Builder jungle() { throw new UnsupportedOperationException(); }
	private static TreeFeatureConfig.Builder fancyOak() { throw new UnsupportedOperationException(); }
	private static TreeFeatureConfig.Builder cherry() { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
