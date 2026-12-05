package net.minecraft.fluid;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap;
import it.unimi.dsi.fastutil.shorts.Short2BooleanMap;
import it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.block.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import java.util.Map;
import java.util.Map.Entry;

public abstract class FlowableFluid extends Fluid {
	public static BooleanProperty FALLING;
	public static IntProperty LEVEL;
	private static int FLOW_CACHE_SIZE;
	private static ThreadLocal<Object2ByteLinkedOpenHashMap<NeighborGroup>> FLOW_CACHE;
	private Map<FluidState, VoxelShape> shapeCache;
	protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity(BlockView world, BlockPos pos, FluidState state) { throw new UnsupportedOperationException(); }
	private boolean isEmptyOrThis(FluidState state) { throw new UnsupportedOperationException(); }
	protected boolean isFlowBlocked(BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected void tryFlow(ServerWorld world, BlockPos fluidPos, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	private void flowToSides(ServerWorld world, BlockPos pos, FluidState fluidState, BlockState blockState) { throw new UnsupportedOperationException(); }
	protected FluidState getUpdatedState(ServerWorld world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean receivesFlow(Direction face, BlockView world, BlockPos pos, BlockState state, BlockPos fromPos, BlockState fromState) { throw new UnsupportedOperationException(); }
	public abstract Fluid getFlowing();
	public FluidState getFlowing(int level, boolean falling) { throw new UnsupportedOperationException(); }
	public abstract Fluid getStill();
	public FluidState getStill(boolean falling) { throw new UnsupportedOperationException(); }
	protected abstract boolean isInfinite(ServerWorld world);
	protected void flow(WorldAccess world, BlockPos pos, BlockState state, Direction direction, FluidState fluidState) { throw new UnsupportedOperationException(); }
	protected abstract void beforeBreakingBlock(WorldAccess world, BlockPos pos, BlockState state);
	protected int getMinFlowDownDistance(WorldView world, BlockPos pos, int depth, Direction excludeDirection, BlockState state, SpreadCache spreadCache) { throw new UnsupportedOperationException(); }
	boolean canFlowDownTo(BlockView world, BlockPos pos, BlockState state, BlockPos fromPos, BlockState fromState) { throw new UnsupportedOperationException(); }
	private boolean canFlowThrough(BlockView world, Fluid fluid, BlockPos pos, BlockState state, Direction face, BlockPos fromPos, BlockState fromState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	private boolean canFlowThrough(BlockView world, BlockPos pos, BlockState state, Direction face, BlockPos fromPos, BlockState fromState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	private boolean isMatchingAndStill(FluidState state) { throw new UnsupportedOperationException(); }
	protected abstract int getMaxFlowDistance(WorldView world);
	private int countNeighboringSources(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected Map<Direction, FluidState> getSpread(ServerWorld world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean canFill(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean canFill(BlockView world, BlockPos pos, BlockState state, Fluid fluid) { throw new UnsupportedOperationException(); }
	private static boolean canFillWithFluid(BlockView world, BlockPos pos, BlockState state, Fluid fluid) { throw new UnsupportedOperationException(); }
	protected abstract int getLevelDecreasePerBlock(WorldView world);
	protected int getNextTickDelay(World world, BlockPos pos, FluidState oldState, FluidState newState) { throw new UnsupportedOperationException(); }
	public void onScheduledTick(ServerWorld world, BlockPos pos, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	protected static int getBlockStateLevel(FluidState state) { throw new UnsupportedOperationException(); }
	private static boolean isFluidAboveEqual(FluidState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getHeight(FluidState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getHeight(FluidState state) { throw new UnsupportedOperationException(); }
	public abstract int getLevel(FluidState state);
	public VoxelShape getShape(FluidState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	record NeighborGroup(BlockState self, BlockState other, Direction facing) {
		public boolean equals(Object obj) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
	}
	protected class SpreadCache {
		private BlockView world;
		private BlockPos startPos;
		private Short2ObjectMap<BlockState> stateCache;
		private Short2BooleanMap flowDownCache;
		public SpreadCache(BlockView world, BlockPos startPos) { throw new UnsupportedOperationException(); }
		public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
		private BlockState getBlockState(BlockPos pos, short packed) { throw new UnsupportedOperationException(); }
		public boolean canFlowDownTo(BlockPos pos) { throw new UnsupportedOperationException(); }
		private short pack(BlockPos pos) { throw new UnsupportedOperationException(); }
		public SpreadCache() {}
	}
}
