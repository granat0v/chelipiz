package net.minecraft.world.gen.stateprovider;

import com.mojang.datafixers.Products.P4;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.block.BlockState;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class NoiseBlockStateProvider extends AbstractNoiseBlockStateProvider {
	public static MapCodec<NoiseBlockStateProvider> CODEC;
	protected List<BlockState> states;
	protected static <P extends NoiseBlockStateProvider>P4<Mu<P>, Long, DoublePerlinNoiseSampler.NoiseParameters, Float, List<BlockState>> fillNoiseCodecFields(Instance<P> instance) { throw new UnsupportedOperationException(); }
	public NoiseBlockStateProvider(long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale, List<BlockState> states) { throw new UnsupportedOperationException(); }
	protected BlockStateProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockState get(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateFromList(List<BlockState> states, BlockPos pos, double scale) { throw new UnsupportedOperationException(); }
	protected BlockState getStateAtValue(List<BlockState> states, double value) { throw new UnsupportedOperationException(); }
	public NoiseBlockStateProvider() {}
}
