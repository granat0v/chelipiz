package net.minecraft.util.shape;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import net.minecraft.util.math.Direction;

public class SlicedVoxelShape extends VoxelShape {
	private VoxelShape shape;
	private Direction.Axis axis;
	private static DoubleList POINTS;
	public SlicedVoxelShape(VoxelShape shape, Direction.Axis axis, int sliceWidth) { throw new UnsupportedOperationException(); }
	private static VoxelSet createVoxelSet(VoxelSet voxelSet, Direction.Axis axis, int sliceWidth) { throw new UnsupportedOperationException(); }
	public DoubleList getPointPositions(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public SlicedVoxelShape() {}
}
