package net.minecraft.world.gen.feature;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.collection.Pool;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.PillarBlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;

public class PileConfiguredFeatures {
	public static RegistryKey<ConfiguredFeature<?, ?>> PILE_HAY;
	public static RegistryKey<ConfiguredFeature<?, ?>> PILE_MELON;
	public static RegistryKey<ConfiguredFeature<?, ?>> PILE_SNOW;
	public static RegistryKey<ConfiguredFeature<?, ?>> PILE_ICE;
	public static RegistryKey<ConfiguredFeature<?, ?>> PILE_PUMPKIN;
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
}
