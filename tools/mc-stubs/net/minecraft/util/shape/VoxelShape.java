package net.minecraft.util.shape;

import com.google.common.collect.Lists;
import com.google.common.math.DoubleMath;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import net.minecraft.util.Util;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public abstract class VoxelShape {
	protected VoxelSet voxels;
	private VoxelShape [] shapeCache;
	public VoxelShape(VoxelSet voxels) { throw new UnsupportedOperationException(); }
	public double getMin(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public double getMax(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Box getBoundingBox() { throw new UnsupportedOperationException(); }
	public VoxelShape asCuboid() { throw new UnsupportedOperationException(); }
	protected double getPointPosition(Direction.Axis axis, int index) { throw new UnsupportedOperationException(); }
	public abstract DoubleList getPointPositions(Direction.Axis axis);
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public VoxelShape offset(Vec3d vec3d) { throw new UnsupportedOperationException(); }
	public VoxelShape offset(Vec3i vec) { throw new UnsupportedOperationException(); }
	public VoxelShape offset(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public VoxelShape simplify() { throw new UnsupportedOperationException(); }
	public void forEachEdge(VoxelShapes.BoxConsumer consumer) { throw new UnsupportedOperationException(); }
	public void forEachBox(VoxelShapes.BoxConsumer consumer) { throw new UnsupportedOperationException(); }
	public List<Box> getBoundingBoxes() { throw new UnsupportedOperationException(); }
	public double getStartingCoord(Direction.Axis axis, double from, double to) { throw new UnsupportedOperationException(); }
	public double getEndingCoord(Direction.Axis axis, double from, double to) { throw new UnsupportedOperationException(); }
	protected int getCoordIndex(Direction.Axis axis, double coord) { throw new UnsupportedOperationException(); }
	public BlockHitResult raycast(Vec3d start, Vec3d end, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Optional<Vec3d> getClosestPointTo(Vec3d target) { throw new UnsupportedOperationException(); }
	public VoxelShape getFace(Direction facing) { throw new UnsupportedOperationException(); }
	private VoxelShape getUncachedFace(Direction facing) { throw new UnsupportedOperationException(); }
	protected boolean isCube() { throw new UnsupportedOperationException(); }
	private boolean isSquare(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public double calculateMaxDistance(Direction.Axis axis, Box box, double maxDist) { throw new UnsupportedOperationException(); }
	protected double calculateMaxDistance(AxisCycleDirection axisCycle, Box box, double maxDist) { throw new UnsupportedOperationException(); }
	public boolean equals(Object object) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public VoxelShape() {}
}
