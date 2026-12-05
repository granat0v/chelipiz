package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;
import java.util.function.Function;

public class LeafLitterBlock extends PlantBlock implements Segmented {
	public static MapCodec<LeafLitterBlock> CODEC;
	public static EnumProperty<Direction> HORIZONTAL_FACING;
	private Function<BlockState, VoxelShape> shapeFunction;
	public LeafLitterBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	protected MapCodec<LeafLitterBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public LeafLitterBlock() {}
}
