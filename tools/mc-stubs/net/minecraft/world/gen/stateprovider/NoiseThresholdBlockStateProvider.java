package net.minecraft.world.gen.stateprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class NoiseThresholdBlockStateProvider extends AbstractNoiseBlockStateProvider {
	public static MapCodec<NoiseThresholdBlockStateProvider> CODEC;
	private float threshold;
	private float highChance;
	private BlockState defaultState;
	private List<BlockState> lowStates;
	private List<BlockState> highStates;
	public NoiseThresholdBlockStateProvider(long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale, float threshold, float highChance, BlockState defaultState, List<BlockState> lowStates, List<BlockState> highStates) { throw new UnsupportedOperationException(); }
	protected BlockStateProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockState get(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public NoiseThresholdBlockStateProvider() {}
}
