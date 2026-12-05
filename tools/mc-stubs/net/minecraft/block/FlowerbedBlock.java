package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import java.util.function.Function;

public class FlowerbedBlock extends PlantBlock implements Fertilizable, Segmented {
	public static MapCodec<FlowerbedBlock> CODEC;
	public static EnumProperty<Direction> HORIZONTAL_FACING;
	public static IntProperty FLOWER_AMOUNT;
	private Function<BlockState, VoxelShape> shapeFunction;
	public MapCodec<FlowerbedBlock> getCodec() { throw new UnsupportedOperationException(); }
	public FlowerbedBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private Function<BlockState, VoxelShape> createShapeFunction() { throw new UnsupportedOperationException(); }
	public BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public boolean canReplace(BlockState state, ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public double getHeight() { throw new UnsupportedOperationException(); }
	public IntProperty getAmountProperty() { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public FlowerbedBlock() {}
}
