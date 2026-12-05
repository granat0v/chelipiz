package net.minecraft.world.gen.feature;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
import java.util.List;

public class NetherConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> DELTA;
	public static RegistryKey<ConfiguredFeature<?, ?>> SMALL_BASALT_COLUMNS;
	public static RegistryKey<ConfiguredFeature<?, ?>> SMALL_BASALT_COLUMNS_TEMP;
	public static RegistryKey<ConfiguredFeature<?, ?>> BASALT_BLOBS;
	public static RegistryKey<ConfiguredFeature<?, ?>> BLACKSTONE_BLOBS;
	public static RegistryKey<ConfiguredFeature<?, ?>> GLOWSTONE_EXTRA;
	public static RegistryKey<ConfiguredFeature<?, ?>> CRIMSON_FOREST_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> CRIMSON_FOREST_VEGETATION_BONEMEAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> WARPED_FOREST_VEGETATION;
	public static RegistryKey<ConfiguredFeature<?, ?>> WARPED_FOREST_VEGETATION_BONEMEAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> NETHER_SPROUTS;
	public static RegistryKey<ConfiguredFeature<?, ?>> NETHER_SPROUTS_BONEMEAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> TWISTING_VINES;
	public static RegistryKey<ConfiguredFeature<?, ?>> TWISTING_VINES_BONEMEAL;
	public static RegistryKey<ConfiguredFeature<?, ?>> WEEPING_VINES;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_CRIMSON_ROOTS;
	public static RegistryKey<ConfiguredFeature<?, ?>> BASALT_PILLAR;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPRING_LAVA_NETHER;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPRING_NETHER_CLOSED;
	public static RegistryKey<ConfiguredFeature<?, ?>> SPRING_NETHER_OPEN;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_FIRE;
	public static RegistryKey<ConfiguredFeature<?, ?>> PATCH_SOUL_FIRE;
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
