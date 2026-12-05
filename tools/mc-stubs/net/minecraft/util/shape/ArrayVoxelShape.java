package net.minecraft.util.shape;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;
import java.util.Arrays;

public class ArrayVoxelShape extends VoxelShape {
	private DoubleList xPoints;
	private DoubleList yPoints;
	private DoubleList zPoints;
	public ArrayVoxelShape(VoxelSet shape, double[] xPoints, double[] yPoints, double[] zPoints) { throw new UnsupportedOperationException(); }
	public ArrayVoxelShape(VoxelSet shape, DoubleList xPoints, DoubleList yPoints, DoubleList zPoints) { throw new UnsupportedOperationException(); }
	public DoubleList getPointPositions(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public ArrayVoxelShape() {}
}
