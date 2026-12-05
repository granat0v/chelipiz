package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.enums.BlockHalf;
import net.minecraft.block.enums.StairShape;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.DirectionTransformation;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import java.util.Map;

public class StairsBlock extends Block implements Waterloggable {
	public static MapCodec<StairsBlock> CODEC;
	public static EnumProperty<Direction> FACING;
	public static EnumProperty<BlockHalf> HALF;
	public static EnumProperty<StairShape> SHAPE;
	public static BooleanProperty WATERLOGGED;
	private static VoxelShape OUTER_SHAPE;
	private static VoxelShape STRAIGHT_SHAPE;
	private static VoxelShape INNER_SHAPE;
	private static Map<Direction, VoxelShape> OUTER_BOTTOM_SHAPES;
	private static Map<Direction, VoxelShape> STRAIGHT_BOTTOM_SHAPES;
	private static Map<Direction, VoxelShape> INNER_BOTTOM_SHAPES;
	private static Map<Direction, VoxelShape> OUTER_TOP_SHAPES;
	private static Map<Direction, VoxelShape> STRAIGHT_TOP_SHAPES;
	private static Map<Direction, VoxelShape> INNER_TOP_SHAPES;
	private Block baseBlock;
	protected BlockState baseBlockState;
	public MapCodec<? extends StairsBlock> getCodec() { throw new UnsupportedOperationException(); }
	public StairsBlock(BlockState baseBlockState, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean hasSidedTransparency(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public float getBlastResistance() { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	private static StairShape getStairShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isDifferentOrientation(BlockState state, BlockView world, BlockPos pos, Direction dir) { throw new UnsupportedOperationException(); }
	public static boolean isStairs(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public StairsBlock() {}
}
