package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.fluid.Fluids;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class CoralWallFanBlock extends DeadCoralWallFanBlock {
	public static MapCodec<CoralWallFanBlock> CODEC;
	private Block deadCoralBlock;
	public MapCodec<CoralWallFanBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CoralWallFanBlock(Block deadCoralBlock, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public CoralWallFanBlock() {}
}
