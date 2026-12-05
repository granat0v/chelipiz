package net.minecraft.world.gen.feature;

import net.minecraft.block.Blocks;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.heightprovider.UniformHeightProvider;
import net.minecraft.world.gen.heightprovider.VeryBiasedToBottomHeightProvider;
import net.minecraft.world.gen.placementmodifier.*;

public class MiscPlacedFeatures {
	public static RegistryKey<PlacedFeature> ICE_SPIKE;
	public static RegistryKey<PlacedFeature> ICE_PATCH;
	public static RegistryKey<PlacedFeature> FOREST_ROCK;
	public static RegistryKey<PlacedFeature> ICEBERG_PACKED;
	public static RegistryKey<PlacedFeature> ICEBERG_BLUE;
	public static RegistryKey<PlacedFeature> BLUE_ICE;
	public static RegistryKey<PlacedFeature> LAKE_LAVA_UNDERGROUND;
	public static RegistryKey<PlacedFeature> LAKE_LAVA_SURFACE;
	public static RegistryKey<PlacedFeature> DISK_CLAY;
	public static RegistryKey<PlacedFeature> DISK_GRAVEL;
	public static RegistryKey<PlacedFeature> DISK_SAND;
	public static RegistryKey<PlacedFeature> DISK_GRASS;
	public static RegistryKey<PlacedFeature> FREEZE_TOP_LAYER;
	public static RegistryKey<PlacedFeature> VOID_START_PLATFORM;
	public static RegistryKey<PlacedFeature> DESERT_WELL;
	public static RegistryKey<PlacedFeature> SPRING_LAVA;
	public static RegistryKey<PlacedFeature> SPRING_LAVA_FROZEN;
	public static RegistryKey<PlacedFeature> SPRING_WATER;
	public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) { throw new UnsupportedOperationException(); }
}
