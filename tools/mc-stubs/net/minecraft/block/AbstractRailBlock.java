package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.enums.RailShape;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;

public abstract class AbstractRailBlock extends Block implements Waterloggable {
	public static BooleanProperty WATERLOGGED;
	private static VoxelShape STRAIGHT_SHAPE;
	private static VoxelShape ASCENDING_SHAPE;
	private boolean forbidCurves;
	public static boolean isRail(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isRail(BlockState state) { throw new UnsupportedOperationException(); }
	public AbstractRailBlock(boolean forbidCurves, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends AbstractRailBlock> getCodec();
	public boolean cannotMakeCurves() { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected BlockState updateCurves(BlockState state, World world, BlockPos pos, boolean notify) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private static boolean shouldDropRail(BlockPos pos, World world, RailShape shape) { throw new UnsupportedOperationException(); }
	protected void updateBlockState(BlockState state, World world, BlockPos pos, Block neighbor) { throw new UnsupportedOperationException(); }
	protected BlockState updateBlockState(World world, BlockPos pos, BlockState state, boolean forceUpdate) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public abstract Property<RailShape> getShapeProperty();
	protected RailShape rotateShape(RailShape shape, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected RailShape mirrorShape(RailShape shape, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected FluidState getFluidState(BlockState state) { throw new UnsupportedOperationException(); }
	public AbstractRailBlock() {}
}
