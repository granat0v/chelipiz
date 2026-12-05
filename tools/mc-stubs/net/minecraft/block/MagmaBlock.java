package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class MagmaBlock extends Block {
	public static MapCodec<MagmaBlock> CODEC;
	private static int SCHEDULED_TICK_DELAY;
	public MapCodec<MagmaBlock> getCodec() { throw new UnsupportedOperationException(); }
	public MagmaBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	public MagmaBlock() {}
}
