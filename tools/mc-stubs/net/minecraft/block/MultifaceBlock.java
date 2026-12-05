package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Function;

public class MultifaceBlock extends Block implements Waterloggable {
	public static MapCodec<MultifaceBlock> CODEC;
	public static BooleanProperty WATERLOGGED;
	private static Map<Direction, BooleanProperty> FACING_PROPERTIES;
	protected static Direction[] DIRECTIONS;
	private Function<BlockState, VoxelShape> shapeFunction;
	private boolean hasAllHorizontalDirections;
	private boolean canMirrorX;
	private boolean canMirrorZ;
	protected MapCodec<? extends MultifaceBlock> getCodec() { throw new UnsupportedOperationException(); }
	public MultifaceBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	public static Set<Direction> collectDirections(BlockState state) { throw new UnsupportedOperationException(); }
	public static Set<Direction> flagToDirections(byte flag) { throw new UnsupportedOperationException(); }
	public static byte directionsToFlag(Collection<Direction> directions) { throw new UnsupportedOperationException(); }
	protected boolean canHaveDirection(Direction direction) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public boolean canGrowWithDirection(BlockView world, BlockState state, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public BlockState withDirection(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	private BlockState mirror(BlockState state, Function<Direction, Direction> mirror) { throw new UnsupportedOperationException(); }
	public static boolean hasDirection(BlockState state, Direction direction) { throw new UnsupportedOperationException(); }
	public static boolean canGrowOn(BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public static boolean canGrowOn(BlockView world, Direction direction, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static BlockState disableDirection(BlockState state, BooleanProperty direction) { throw new UnsupportedOperationException(); }
	public static BooleanProperty getProperty(Direction direction) { throw new UnsupportedOperationException(); }
	private static BlockState withAllDirections(StateManager<Block, BlockState> stateManager) { throw new UnsupportedOperationException(); }
	protected static boolean hasAnyDirection(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean isNotFullBlock(BlockState state) { throw new UnsupportedOperationException(); }
	public MultifaceBlock() {}
}
