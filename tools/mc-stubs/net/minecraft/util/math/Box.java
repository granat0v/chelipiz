package net.minecraft.util.math;

import net.minecraft.util.hit.BlockHitResult;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class Box {
	private static double EPSILON;
	public double minX;
	public double minY;
	public double minZ;
	public double maxX;
	public double maxY;
	public double maxZ;
	public Box(double x1, double y1, double z1, double x2, double y2, double z2) { throw new UnsupportedOperationException(); }
	public Box(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Box(Vec3d pos1, Vec3d pos2) { throw new UnsupportedOperationException(); }
	public static Box from(BlockBox mutable) { throw new UnsupportedOperationException(); }
	public static Box from(Vec3d pos) { throw new UnsupportedOperationException(); }
	public static Box enclosing(BlockPos pos1, BlockPos pos2) { throw new UnsupportedOperationException(); }
	public Box withMinX(double minX) { throw new UnsupportedOperationException(); }
	public Box withMinY(double minY) { throw new UnsupportedOperationException(); }
	public Box withMinZ(double minZ) { throw new UnsupportedOperationException(); }
	public Box withMaxX(double maxX) { throw new UnsupportedOperationException(); }
	public Box withMaxY(double maxY) { throw new UnsupportedOperationException(); }
	public Box withMaxZ(double maxZ) { throw new UnsupportedOperationException(); }
	public double getMin(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public double getMax(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public Box shrink(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Box stretch(Vec3d scale) { throw new UnsupportedOperationException(); }
	public Box stretch(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Box expand(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Box expand(double value) { throw new UnsupportedOperationException(); }
	public Box intersection(Box box) { throw new UnsupportedOperationException(); }
	public Box union(Box box) { throw new UnsupportedOperationException(); }
	public Box offset(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Box offset(BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public Box offset(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Box offset(Vector3f offset) { throw new UnsupportedOperationException(); }
	public boolean intersects(Box box) { throw new UnsupportedOperationException(); }
	public boolean intersects(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) { throw new UnsupportedOperationException(); }
	public boolean intersects(Vec3d pos1, Vec3d pos2) { throw new UnsupportedOperationException(); }
	public boolean contains(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean contains(Vec3d pos) { throw new UnsupportedOperationException(); }
	public boolean contains(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public double getAverageSideLength() { throw new UnsupportedOperationException(); }
	public double getLengthX() { throw new UnsupportedOperationException(); }
	public double getLengthY() { throw new UnsupportedOperationException(); }
	public double getLengthZ() { throw new UnsupportedOperationException(); }
	public Box contract(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Box contract(double value) { throw new UnsupportedOperationException(); }
	public Optional<Vec3d> raycast(Vec3d from, Vec3d to) { throw new UnsupportedOperationException(); }
	public static Optional<Vec3d> raycast(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Vec3d from, Vec3d to) { throw new UnsupportedOperationException(); }
	public static BlockHitResult raycast(Iterable<Box> boxes, Vec3d from, Vec3d to, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Direction traceCollisionSide(Box box, Vec3d intersectingVector, double[] traceDistanceResult, Direction approachDirection, double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	private static Direction traceCollisionSide(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Vec3d intersectingVector, double[] traceDistanceResult, Direction approachDirection, double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	private static Direction traceCollisionSide(double[] traceDistanceResult, Direction approachDirection, double deltaX, double deltaY, double deltaZ, double begin, double minX, double maxX, double minZ, double maxZ, Direction resultDirection, double startX, double startY, double startZ) { throw new UnsupportedOperationException(); }
	public boolean collides(Vec3d pos, List<Box> boundingBoxes) { throw new UnsupportedOperationException(); }
	public double squaredMagnitude(Vec3d pos) { throw new UnsupportedOperationException(); }
	public double squaredMagnitude(Box other) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean isNaN() { throw new UnsupportedOperationException(); }
	public Vec3d getCenter() { throw new UnsupportedOperationException(); }
	public Vec3d getHorizontalCenter() { throw new UnsupportedOperationException(); }
	public Vec3d getMinPos() { throw new UnsupportedOperationException(); }
	public Vec3d getMaxPos() { throw new UnsupportedOperationException(); }
	public static Box of(Vec3d center, double dx, double dy, double dz) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private float minX;
		private float minY;
		private float minZ;
		private float maxX;
		private float maxY;
		private float maxZ;
		public void encompass(Vector3fc vec) { throw new UnsupportedOperationException(); }
		public Box build() { throw new UnsupportedOperationException(); }
	}
	public Box() {}
}
