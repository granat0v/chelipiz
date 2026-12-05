package net.minecraft.world.gen.stateprovider;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class BlockStateProviderType<P> {
	public static BlockStateProviderType<SimpleBlockStateProvider> SIMPLE_STATE_PROVIDER;
	public static BlockStateProviderType<WeightedBlockStateProvider> WEIGHTED_STATE_PROVIDER;
	public static BlockStateProviderType<NoiseThresholdBlockStateProvider> NOISE_THRESHOLD_PROVIDER;
	public static BlockStateProviderType<NoiseBlockStateProvider> NOISE_PROVIDER;
	public static BlockStateProviderType<DualNoiseBlockStateProvider> DUAL_NOISE_PROVIDER;
	public static BlockStateProviderType<PillarBlockStateProvider> ROTATED_BLOCK_PROVIDER;
	public static BlockStateProviderType<RandomizedIntBlockStateProvider> RANDOMIZED_INT_STATE_PROVIDER;
	private MapCodec<P> codec;
	private static <P extends BlockStateProvider>BlockStateProviderType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public BlockStateProviderType(MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public MapCodec<P> getCodec() { throw new UnsupportedOperationException(); }
	public BlockStateProviderType() {}
}
