package net.minecraft.world.gen.feature;

import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Direction;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.placementmodifier.*;
import java.util.List;

public class TreePlacedFeatures {
	public static RegistryKey<PlacedFeature> CRIMSON_FUNGI;
	public static RegistryKey<PlacedFeature> WARPED_FUNGI;
	public static RegistryKey<PlacedFeature> OAK_CHECKED;
	public static RegistryKey<PlacedFeature> DARK_OAK_CHECKED;
	public static RegistryKey<PlacedFeature> PALE_OAK_CHECKED;
	public static RegistryKey<PlacedFeature> PALE_OAK_CREAKING_CHECKED;
	public static RegistryKey<PlacedFeature> BIRCH_CHECKED;
	public static RegistryKey<PlacedFeature> ACACIA_CHECKED;
	public static RegistryKey<PlacedFeature> SPRUCE_CHECKED;
	public static RegistryKey<PlacedFeature> MANGROVE_CHECKED;
	public static RegistryKey<PlacedFeature> CHERRY_CHECKED;
	public static RegistryKey<PlacedFeature> PINE_ON_SNOW;
	public static RegistryKey<PlacedFeature> SPRUCE_ON_SNOW;
	public static RegistryKey<PlacedFeature> PINE_CHECKED;
	public static RegistryKey<PlacedFeature> JUNGLE_TREE;
	public static RegistryKey<PlacedFeature> FANCY_OAK_CHECKED;
	public static RegistryKey<PlacedFeature> MEGA_JUNGLE_TREE_CHECKED;
	public static RegistryKey<PlacedFeature> MEGA_SPRUCE_CHECKED;
	public static RegistryKey<PlacedFeature> MEGA_PINE_CHECKED;
	public static RegistryKey<PlacedFeature> TALL_MANGROVE_CHECKED;
	public static RegistryKey<PlacedFeature> JUNGLE_BUSH;
	public static RegistryKey<PlacedFeature> SUPER_BIRCH_BEES_0002;
	public static RegistryKey<PlacedFeature> SUPER_BIRCH_BEES;
	public static RegistryKey<PlacedFeature> OAK_BEES_0002;
	public static RegistryKey<PlacedFeature> OAK_BEES_002;
	public static RegistryKey<PlacedFeature> BIRCH_BEES_0002;
	public static RegistryKey<PlacedFeature> BIRCH_BEES_002_LEAF_LITTER;
	public static RegistryKey<PlacedFeature> BIRCH_BEES_002;
	public static RegistryKey<PlacedFeature> FANCY_OAK_BEES_0002;
	public static RegistryKey<PlacedFeature> FANCY_OAK_BEES_002;
	public static RegistryKey<PlacedFeature> FANCY_OAK_BEES;
	public static RegistryKey<PlacedFeature> CHERRY_BEES_005;
	public static RegistryKey<PlacedFeature> OAK_LEAF_LITTER;
	public static RegistryKey<PlacedFeature> DARK_OAK_LEAF_LITTER;
	public static RegistryKey<PlacedFeature> BIRCH_LEAF_LITTER;
	public static RegistryKey<PlacedFeature> FANCY_OAK_LEAF_LITTER;
	public static RegistryKey<PlacedFeature> FALLEN_OAK_TREE;
	public static RegistryKey<PlacedFeature> FALLEN_BIRCH_TREE;
	public static RegistryKey<PlacedFeature> FALLEN_SUPER_BIRCH_TREE;
	public static RegistryKey<PlacedFeature> FALLEN_SPRUCE_TREE;
	public static RegistryKey<PlacedFeature> FALLEN_JUNGLE_TREE;
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
}
