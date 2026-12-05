package net.minecraft.fluid;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;

public class EmptyFluid extends Fluid {
	public Item getBucketItem() { throw new UnsupportedOperationException(); }
	public boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction) { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity(BlockView world, BlockPos pos, FluidState state) { throw new UnsupportedOperationException(); }
	public int getTickRate(WorldView world) { throw new UnsupportedOperationException(); }
	protected boolean isEmpty() { throw new UnsupportedOperationException(); }
	protected float getBlastResistance() { throw new UnsupportedOperationException(); }
	public float getHeight(FluidState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getHeight(FluidState state) { throw new UnsupportedOperationException(); }
	protected BlockState toBlockState(FluidState state) { throw new UnsupportedOperationException(); }
	public boolean isStill(FluidState state) { throw new UnsupportedOperationException(); }
	public int getLevel(FluidState state) { throw new UnsupportedOperationException(); }
	public VoxelShape getShape(FluidState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
}
