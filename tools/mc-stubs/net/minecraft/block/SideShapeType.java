package net.minecraft.block;

import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public enum SideShapeType {
	FULL, CENTER, RIGID;
	public boolean matches(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
}
