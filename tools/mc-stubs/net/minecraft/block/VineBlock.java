package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;

public class VineBlock extends Block {
	public static MapCodec<VineBlock> CODEC;
	public static BooleanProperty UP;
	public static BooleanProperty NORTH;
	public static BooleanProperty EAST;
	public static BooleanProperty SOUTH;
	public static BooleanProperty WEST;
	public static Map<Direction, BooleanProperty> FACING_PROPERTIES;
	private Function<BlockState, VoxelShape> shapeFunction;
	public MapCodec<VineBlock> getCodec() { throw new UnsupportedOperationException(); }
	public VineBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean hasAdjacentBlocks(BlockState state) { throw new UnsupportedOperationException(); }
	private int getAdjacentBlockCount(BlockState state) { throw new UnsupportedOperationException(); }
	private boolean shouldHaveSide(BlockView world, BlockPos pos, Direction side) { throw new UnsupportedOperationException(); }
	public static boolean shouldConnectTo(BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private BlockState getPlacementShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private BlockState getGrownState(BlockState above, BlockState state, Random random) { throw new UnsupportedOperationException(); }
	private boolean hasHorizontalSide(BlockState state) { throw new UnsupportedOperationException(); }
	private static int GROWTH_RADIUS;
	private static int MAX_VINES_IN_AREA;
	private boolean canGrowAt(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public static BooleanProperty getFacingProperty(Direction direction) { throw new UnsupportedOperationException(); }
	public VineBlock() {}
}
