package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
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
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class ScaffoldingBlock extends Block implements Waterloggable {
	public static MapCodec<ScaffoldingBlock> CODEC;
	private static int TICK_DELAY;
	private static VoxelShape NORMAL_OUTLINE_SHAPE;
	private static VoxelShape COLLISION_SHAPE;
	private static VoxelShape BOTTOM_OUTLINE_SHAPE;
	private static VoxelShape OUTLINE_SHAPE;
	public static int MAX_DISTANCE;
	public static IntProperty DISTANCE;
	public static BooleanProperty WATERLOGGED;
	public static BooleanProperty BOTTOM;
	public MapCodec<ScaffoldingBlock> getCodec() { throw new UnsupportedOperationException(); }
	public ScaffoldingBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	private boolean shouldBeBottom(BlockView world, BlockPos pos, int distance) { throw new UnsupportedOperationException(); }
	public static int calculateDistance(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ScaffoldingBlock() {}
}
