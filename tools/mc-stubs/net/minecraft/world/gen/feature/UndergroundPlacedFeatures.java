package net.minecraft.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ClampedNormalIntProvider;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.placementmodifier.*;

public class UndergroundPlacedFeatures {
	public static RegistryKey<PlacedFeature> MONSTER_ROOM;
	public static RegistryKey<PlacedFeature> MONSTER_ROOM_DEEP;
	public static RegistryKey<PlacedFeature> FOSSIL_UPPER;
	public static RegistryKey<PlacedFeature> FOSSIL_LOWER;
	public static RegistryKey<PlacedFeature> DRIPSTONE_CLUSTER;
	public static RegistryKey<PlacedFeature> LARGE_DRIPSTONE;
	public static RegistryKey<PlacedFeature> POINTED_DRIPSTONE;
	public static RegistryKey<PlacedFeature> UNDERWATER_MAGMA;
	public static RegistryKey<PlacedFeature> GLOW_LICHEN;
	public static RegistryKey<PlacedFeature> ROOTED_AZALEA_TREE;
	public static RegistryKey<PlacedFeature> CAVE_VINES;
	public static RegistryKey<PlacedFeature> LUSH_CAVES_VEGETATION;
	public static RegistryKey<PlacedFeature> LUSH_CAVES_CLAY;
	public static RegistryKey<PlacedFeature> LUSH_CAVES_CEILING_VEGETATION;
	public static RegistryKey<PlacedFeature> SPORE_BLOSSOM;
	public static RegistryKey<PlacedFeature> CLASSIC_VINES_CAVE_FEATURE;
	public static RegistryKey<PlacedFeature> AMETHYST_GEODE;
	public static RegistryKey<PlacedFeature> SCULK_PATCH_DEEP_DARK;
	public static RegistryKey<PlacedFeature> SCULK_PATCH_ANCIENT_CITY;
	public static RegistryKey<PlacedFeature> SCULK_VEIN;
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
}
