package net.minecraft.block;

import com.google.common.base.Predicates;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.pattern.BlockPattern;
import net.minecraft.block.pattern.BlockPatternBuilder;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.predicate.block.BlockStatePredicate;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class EndPortalFrameBlock extends Block {
	public static MapCodec<EndPortalFrameBlock> CODEC;
	public static EnumProperty<Direction> FACING;
	public static BooleanProperty EYE;
	private static VoxelShape FRAME_SHAPE;
	private static VoxelShape FRAME_WITH_EYE_SHAPE;
	private static BlockPattern completedFrame;
	public MapCodec<EndPortalFrameBlock> getCodec() { throw new UnsupportedOperationException(); }
	public EndPortalFrameBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean hasSidedTransparency(BlockState state) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public static BlockPattern getCompletedFramePattern() { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public EndPortalFrameBlock() {}
}
