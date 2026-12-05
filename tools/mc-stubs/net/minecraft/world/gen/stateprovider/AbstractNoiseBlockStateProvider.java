package net.minecraft.world.gen.stateprovider;

import com.mojang.datafixers.Products.P3;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;

public abstract class AbstractNoiseBlockStateProvider extends BlockStateProvider {
	protected long seed;
	protected DoublePerlinNoiseSampler.NoiseParameters noiseParameters;
	protected float scale;
	protected DoublePerlinNoiseSampler noiseSampler;
	protected static <P extends AbstractNoiseBlockStateProvider>P3<Mu<P>, Long, DoublePerlinNoiseSampler.NoiseParameters, Float> fillCodecFields(Instance<P> instance) { throw new UnsupportedOperationException(); }
	public AbstractNoiseBlockStateProvider(long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale) { throw new UnsupportedOperationException(); }
	protected double getNoiseValue(BlockPos pos, double scale) { throw new UnsupportedOperationException(); }
	public AbstractNoiseBlockStateProvider() {}
}
