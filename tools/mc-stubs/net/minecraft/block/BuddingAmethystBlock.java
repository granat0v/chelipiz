package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.fluid.Fluids;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;

public class BuddingAmethystBlock extends AmethystBlock {
	public static MapCodec<BuddingAmethystBlock> CODEC;
	public static int GROW_CHANCE;
	private static Direction[] DIRECTIONS;
	public MapCodec<BuddingAmethystBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BuddingAmethystBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static Block resolveNextGrowthStage(BlockState neighborState, Direction direction) { throw new UnsupportedOperationException(); }
	public static boolean canGrowIn(BlockState state) { throw new UnsupportedOperationException(); }
	public BuddingAmethystBlock() {}
}
