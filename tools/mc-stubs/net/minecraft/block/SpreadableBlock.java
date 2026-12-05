package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.light.ChunkLightProvider;

public abstract class SpreadableBlock extends SnowyBlock {
	public SpreadableBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private static boolean canSurvive(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends SpreadableBlock> getCodec();
	private static boolean canSpread(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public SpreadableBlock() {}
}
