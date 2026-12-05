package net.minecraft.world.gen.feature;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.PredicatedStateProvider;
import java.util.List;

public class MiscConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> ICE_SPIKE;
	public static RegistryKey<ConfiguredFeature<?, ?>> ICE_PATCH;
	public static RegistryKey<ConfiguredFeature<?, ?>> FOREST_ROCK;
	public static RegistryKey<ConfiguredFeature<?, ?>> ICEBERG_PACKED;
	public static RegistryKey<ConfiguredFeature<?, ?>> ICEBERG_BLUE;
	public static RegistryKey<ConfiguredFeature<?, ?>> BLUE_ICE;
	public static RegistryKey<ConfiguredFeature<?, ?>> LAKE_LAVA;
	public static RegistryKey<ConfiguredFeature<?, ?>> DISK_CLAY;
	public static RegistryKey<ConfiguredFeature<?, ?>> DISK_GRAVEL;
	public static RegistryKey<ConfiguredFeature<?, ?>> DISK_SAND;
	public static RegistryKey<ConfiguredFeature<?, ?>> FREEZE_TOP_LAYER;
	public static RegistryKey<ConfiguredFeature<?, ?>> DISK_GRASS;
	public static RegistryKey<ConfiguredFeature<?, ?>> BONUS_CHEST;
	public static RegistryKey<ConfiguredFeature<?, ?>> VOID_START_PLATFORM;
	public static RegistryKey<ConfiguredFeature<?, ?>> DESERT_WELL;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPRING_LAVA_OVERWORLD;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPRING_LAVA_FROZEN;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPRING_WATER;
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
