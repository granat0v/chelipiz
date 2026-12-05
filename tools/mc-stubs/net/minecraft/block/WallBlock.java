package net.minecraft.block;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.WallShape;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;

public class WallBlock extends Block implements Waterloggable {
	public static MapCodec<WallBlock> CODEC;
	public static BooleanProperty UP;
	public static EnumProperty<WallShape> EAST_WALL_SHAPE;
	public static EnumProperty<WallShape> NORTH_WALL_SHAPE;
	public static EnumProperty<WallShape> SOUTH_WALL_SHAPE;
	public static EnumProperty<WallShape> WEST_WALL_SHAPE;
	public static Map<Direction, EnumProperty<WallShape>> WALL_SHAPE_PROPERTIES_BY_DIRECTION;
	public static BooleanProperty WATERLOGGED;
	private Function<BlockState, VoxelShape> outlineShapeFunction;
	private Function<BlockState, VoxelShape> collisionShapeFunction;
	private static VoxelShape POST_SHAPE_FOR_TALL_TEST;
	private static Map<Direction, VoxelShape> WALL_SHAPES_FOR_TALL_TEST_BY_DIRECTION;
	public MapCodec<WallBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WallBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction(float tallHeight, float lowHeight) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	private boolean shouldConnectTo(BlockState state, boolean faceFullSquare, Direction side) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	private static boolean isConnected(BlockState state, Property<WallShape> property) { throw new UnsupportedOperationException(); }
	private static boolean shouldUseTallShape(VoxelShape aboveShape, VoxelShape tallShape) { throw new UnsupportedOperationException(); }
	private BlockState getStateAt(WorldView world, BlockState state, BlockPos pos, BlockState aboveState) { throw new UnsupportedOperationException(); }
	private BlockState getStateWithNeighbor(WorldView world, BlockPos pos, BlockState state, BlockPos neighborPos, BlockState neighborState, Direction direction) { throw new UnsupportedOperationException(); }
	private BlockState getStateWith(WorldView world, BlockState state, BlockPos pos, BlockState aboveState, boolean north, boolean east, boolean south, boolean west) { throw new UnsupportedOperationException(); }
	private boolean shouldHavePost(BlockState state, BlockState aboveState, VoxelShape aboveShape) { throw new UnsupportedOperationException(); }
	private BlockState getStateWith(BlockState state, boolean north, boolean east, boolean south, boolean west, VoxelShape aboveShape) { throw new UnsupportedOperationException(); }
	private WallShape getWallShape(boolean connected, VoxelShape aboveShape, VoxelShape tallShape) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public WallBlock() {}
}
