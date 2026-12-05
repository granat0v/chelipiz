package net.minecraft.world.gen;

import net.minecraft.block.BlockState;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import org.jspecify.annotations.Nullable;

public record ChainedBlockSource(ChunkNoiseSampler.BlockStateSampler samplers) implements ChunkNoiseSampler.BlockStateSampler {
	public BlockState sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
}
