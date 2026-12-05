package net.minecraft.util.shape;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Maps;
import com.google.common.math.DoubleMath;
import com.google.common.math.IntMath;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import net.minecraft.block.enums.BlockFace;
import net.minecraft.util.Util;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.*;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

public final class VoxelShapes {
	public static double MIN_SIZE;
	public static double MERGE_EPSILON;
	private static VoxelShape FULL_CUBE;
	private static Vec3d BLOCK_CENTER;
	public static VoxelShape UNBOUNDED;
	private static VoxelShape EMPTY;
	public static VoxelShape empty() { throw new UnsupportedOperationException(); }
	public static VoxelShape fullCube() { throw new UnsupportedOperationException(); }
	public static VoxelShape cuboid(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) { throw new UnsupportedOperationException(); }
	public static VoxelShape cuboidUnchecked(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) { throw new UnsupportedOperationException(); }
	public static VoxelShape cuboid(Box box) { throw new UnsupportedOperationException(); }
	protected static int findRequiredBitResolution(double min, double max) { throw new UnsupportedOperationException(); }
	protected static long lcm(int a, int b) { throw new UnsupportedOperationException(); }
	public static VoxelShape union(VoxelShape first, VoxelShape second) { throw new UnsupportedOperationException(); }
	public static VoxelShape union(VoxelShape first, VoxelShape... others) { throw new UnsupportedOperationException(); }
	public static VoxelShape combineAndSimplify(VoxelShape first, VoxelShape second, BooleanBiFunction function) { throw new UnsupportedOperationException(); }
	public static VoxelShape combine(VoxelShape one, VoxelShape two, BooleanBiFunction function) { throw new UnsupportedOperationException(); }
	public static boolean matchesAnywhere(VoxelShape shape1, VoxelShape shape2, BooleanBiFunction predicate) { throw new UnsupportedOperationException(); }
	private static boolean matchesAnywhere(PairList mergedX, PairList mergedY, PairList mergedZ, VoxelSet shape1, VoxelSet shape2, BooleanBiFunction predicate) { throw new UnsupportedOperationException(); }
	public static double calculateMaxOffset(Direction.Axis axis, Box box, Iterable<VoxelShape> shapes, double maxDist) { throw new UnsupportedOperationException(); }
	public static boolean isSideCovered(VoxelShape shape, VoxelShape neighbor, Direction direction) { throw new UnsupportedOperationException(); }
	public static boolean adjacentSidesCoverSquare(VoxelShape one, VoxelShape two, Direction direction) { throw new UnsupportedOperationException(); }
	public static boolean unionCoversFullCube(VoxelShape one, VoxelShape two) { throw new UnsupportedOperationException(); }
	protected static PairList createListPair(int size, DoubleList first, DoubleList second, boolean includeFirst, boolean includeSecond) { throw new UnsupportedOperationException(); }
	public static VoxelShape transform(VoxelShape shape, DirectionTransformation transformation) { throw new UnsupportedOperationException(); }
	public static VoxelShape transform(VoxelShape shape, DirectionTransformation transformation, Vec3d anchor) { throw new UnsupportedOperationException(); }
	static DoubleList transform(DoubleList pointPositions, boolean flip, double component, double anchor) { throw new UnsupportedOperationException(); }
	public static boolean equal(VoxelShape shape1, VoxelShape shape2) { throw new UnsupportedOperationException(); }
	public static Map<Direction.Axis, VoxelShape> createHorizontalAxisShapeMap(VoxelShape shape) { throw new UnsupportedOperationException(); }
	public static Map<Direction.Axis, VoxelShape> createHorizontalAxisShapeMap(VoxelShape shape, Vec3d anchor) { throw new UnsupportedOperationException(); }
	public static Map<Direction.Axis, VoxelShape> createAxisShapeMap(VoxelShape shape) { throw new UnsupportedOperationException(); }
	public static Map<Direction.Axis, VoxelShape> createAxisShapeMap(VoxelShape shape, Vec3d anchor) { throw new UnsupportedOperationException(); }
	public static Map<Direction, VoxelShape> createHorizontalFacingShapeMap(VoxelShape shape) { throw new UnsupportedOperationException(); }
	public static Map<Direction, VoxelShape> createHorizontalFacingShapeMap(VoxelShape shape, DirectionTransformation transformation) { throw new UnsupportedOperationException(); }
	public static Map<Direction, VoxelShape> createHorizontalFacingShapeMap(VoxelShape shape, DirectionTransformation transformation, Vec3d anchor) { throw new UnsupportedOperationException(); }
	public static Map<Direction, VoxelShape> createFacingShapeMap(VoxelShape shape) { throw new UnsupportedOperationException(); }
	public static Map<Direction, VoxelShape> createFacingShapeMap(VoxelShape shape, Vec3d anchor) { throw new UnsupportedOperationException(); }
	public static Map<Direction, VoxelShape> createFacingShapeMap(VoxelShape shape, DirectionTransformation transformation, Vec3d anchor) { throw new UnsupportedOperationException(); }
	public static Map<BlockFace, Map<Direction, VoxelShape>> createBlockFaceHorizontalFacingShapeMap(VoxelShape shape) { throw new UnsupportedOperationException(); }
	public static Map<BlockFace, Map<Direction, VoxelShape>> createBlockFaceHorizontalFacingShapeMap(VoxelShape shape, DirectionTransformation transformation) { throw new UnsupportedOperationException(); }
	public interface BoxConsumer {
		void consume(double minX, double minY, double minZ, double maxX, double maxY, double maxZ);
	}
}
