package net.minecraft.util.shape;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public final class SimpleVoxelShape extends VoxelShape {
	public SimpleVoxelShape(VoxelSet voxelSet) { throw new UnsupportedOperationException(); }
	public DoubleList getPointPositions(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	protected int getCoordIndex(Direction.Axis axis, double coord) { throw new UnsupportedOperationException(); }
	public SimpleVoxelShape() {}
}
