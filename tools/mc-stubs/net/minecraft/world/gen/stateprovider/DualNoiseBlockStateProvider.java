package net.minecraft.world.gen.stateprovider;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.dynamic.Range;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class DualNoiseBlockStateProvider extends NoiseBlockStateProvider {
	public static MapCodec<DualNoiseBlockStateProvider> DUAL_CODEC;
	private Range<Integer> variety;
	private DoublePerlinNoiseSampler.NoiseParameters slowNoiseParameters;
	private float slowScale;
	private DoublePerlinNoiseSampler slowNoiseSampler;
	public DualNoiseBlockStateProvider(Range<Integer> variety, DoublePerlinNoiseSampler.NoiseParameters slowNoiseParameters, float slowScale, long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale, List<BlockState> states) { throw new UnsupportedOperationException(); }
	protected BlockStateProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockState get(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected double getSlowNoiseValue(BlockPos pos) { throw new UnsupportedOperationException(); }
	public DualNoiseBlockStateProvider() {}
}
