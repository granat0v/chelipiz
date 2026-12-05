package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticleUtil;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.OptionalInt;

public abstract class LeavesBlock extends Block implements Waterloggable {
	public static int MAX_DISTANCE;
	public static IntProperty DISTANCE;
	public static BooleanProperty PERSISTENT;
	public static BooleanProperty WATERLOGGED;
	protected float leafParticleChance;
	private static int DECAY_TICK_DELAY;
	private static boolean cutoutLeaves;
	public abstract MapCodec<? extends LeavesBlock> getCodec();
	public LeavesBlock(float leafParticleChance, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) { throw new UnsupportedOperationException(); }
	public static void setCutoutLeaves(boolean cutoutLeaves) { throw new UnsupportedOperationException(); }
	protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean shouldDecay(BlockState state) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected int getOpacity(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	private static BlockState updateDistanceFromLogs(BlockState state, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int getDistanceFromLog(BlockState state) { throw new UnsupportedOperationException(); }
	public static OptionalInt getOptionalDistanceFromLog(BlockState state) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static void spawnWaterParticle(World world, BlockPos pos, Random random, BlockState state, BlockPos posBelow) { throw new UnsupportedOperationException(); }
	private void spawnLeafParticle(World world, BlockPos pos, Random random, BlockState state, BlockPos posBelow) { throw new UnsupportedOperationException(); }
	protected abstract void spawnLeafParticle(World world, BlockPos pos, Random random);
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public LeavesBlock() {}
}
