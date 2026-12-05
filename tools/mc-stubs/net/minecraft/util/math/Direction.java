package net.minecraft.util.math;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterators;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Contract;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

public enum Direction implements StringIdentifiable {
	DOWN, UP, NORTH, SOUTH, WEST, EAST;
	Direction() {}
	public static StringIdentifiable.EnumCodec<Direction> CODEC;
	public static Codec<Direction> VERTICAL_CODEC;
	public static IntFunction<Direction> INDEX_TO_VALUE_FUNCTION;
	public static PacketCodec<ByteBuf, Direction> PACKET_CODEC;
	public static Codec<Direction> INDEX_CODEC;
	public static Codec<Direction> HORIZONTAL_QUARTER_TURNS_CODEC;
	private static ImmutableList<Direction.Axis> YXZ;
	private static ImmutableList<Direction.Axis> YZX;
	private static Direction[] ALL;
	private static Direction[] VALUES;
	private static Direction[] HORIZONTAL;
	private int index;
	private int oppositeIndex;
	private int horizontalQuarterTurns;
	private String id;
	private Direction.Axis axis;
	private Direction.AxisDirection direction;
	private Vec3i vec3i;
	private Vec3d doubleVector;
	private Vector3fc floatVector;
	Direction(int index, int oppositeIndex, int horizontalQuarterTurns, String id, Direction.AxisDirection direction, Direction.Axis axis, Vec3i vector) { throw new UnsupportedOperationException(); }
	public static Direction[] getEntityFacingOrder(Entity entity) { throw new UnsupportedOperationException(); }
	private static Direction[] listClosest(Direction first, Direction second, Direction third) { throw new UnsupportedOperationException(); }
	public static Direction transform(Matrix4fc matrix, Direction direction) { throw new UnsupportedOperationException(); }
	public static Collection<Direction> shuffle(Random random) { throw new UnsupportedOperationException(); }
	public static Stream<Direction> stream() { throw new UnsupportedOperationException(); }
	public static float getHorizontalDegreesOrThrow(Direction direction) { throw new UnsupportedOperationException(); }
	public Quaternionf getRotationQuaternion() { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public int getHorizontalQuarterTurns() { throw new UnsupportedOperationException(); }
	public Direction.AxisDirection getDirection() { throw new UnsupportedOperationException(); }
	public static Direction getLookDirectionForAxis(Entity entity, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Direction getOpposite() { throw new UnsupportedOperationException(); }
	public Direction rotateClockwise(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Direction rotateCounterclockwise(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Direction rotateYClockwise() { throw new UnsupportedOperationException(); }
	private Direction rotateXClockwise() { throw new UnsupportedOperationException(); }
	private Direction rotateXCounterclockwise() { throw new UnsupportedOperationException(); }
	private Direction rotateZClockwise() { throw new UnsupportedOperationException(); }
	private Direction rotateZCounterclockwise() { throw new UnsupportedOperationException(); }
	public Direction rotateYCounterclockwise() { throw new UnsupportedOperationException(); }
	public int getOffsetX() { throw new UnsupportedOperationException(); }
	public int getOffsetY() { throw new UnsupportedOperationException(); }
	public int getOffsetZ() { throw new UnsupportedOperationException(); }
	public Vector3f getUnitVector() { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public Direction.Axis getAxis() { throw new UnsupportedOperationException(); }
	public static Direction byId(String id) { throw new UnsupportedOperationException(); }
	public static Direction byIndex(int index) { throw new UnsupportedOperationException(); }
	public static Direction fromHorizontalQuarterTurns(int quarterTurns) { throw new UnsupportedOperationException(); }
	public static Direction fromHorizontalDegrees(double angle) { throw new UnsupportedOperationException(); }
	public static Direction from(Direction.Axis axis, Direction.AxisDirection direction) { throw new UnsupportedOperationException(); }
	public float getPositiveHorizontalDegrees() { throw new UnsupportedOperationException(); }
	public static Direction random(Random random) { throw new UnsupportedOperationException(); }
	public static Direction getFacing(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static Direction getFacing(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public static Direction getFacing(Vec3d vec) { throw new UnsupportedOperationException(); }
	public static Direction fromVector(int x, int y, int z, Direction fallback) { throw new UnsupportedOperationException(); }
	public static Direction fromVector(Vec3i vec, Direction fallback) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	private static DataResult<Direction> validateVertical(Direction direction) { throw new UnsupportedOperationException(); }
	public static Direction get(Direction.AxisDirection direction, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Direction.Axis> getCollisionOrder(Vec3d vec3d) { throw new UnsupportedOperationException(); }
	public Vec3i getVector() { throw new UnsupportedOperationException(); }
	public Vec3d getDoubleVector() { throw new UnsupportedOperationException(); }
	public Vector3fc getFloatVector() { throw new UnsupportedOperationException(); }
	public boolean pointsTo(float yaw) { throw new UnsupportedOperationException(); }
	public enum Axis implements StringIdentifiable, Predicate<Direction> {
		X, Y, Z;
		Axis() {}
		public static Direction.Axis[] VALUES;
		public static StringIdentifiable.EnumCodec<Direction.Axis> CODEC;
		private String id;
		Axis(String id) { throw new UnsupportedOperationException(); }
		public static Direction.Axis fromId(String id) { throw new UnsupportedOperationException(); }
		public String getId() { throw new UnsupportedOperationException(); }
		public boolean isVertical() { throw new UnsupportedOperationException(); }
		public boolean isHorizontal() { throw new UnsupportedOperationException(); }
		public Direction getPositiveDirection() { throw new UnsupportedOperationException(); }
		public Direction getNegativeDirection() { throw new UnsupportedOperationException(); }
		public Direction[] getDirections() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public static Direction.Axis pickRandomAxis(Random random) { throw new UnsupportedOperationException(); }
		public boolean test(Direction direction) { throw new UnsupportedOperationException(); }
		public Direction.Type getType() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public int choose(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public double choose(double x, double y, double z) { throw new UnsupportedOperationException(); }
		public boolean choose(boolean x, boolean y, boolean z) { throw new UnsupportedOperationException(); }
	}
	public enum AxisDirection {
		POSITIVE, NEGATIVE;
		AxisDirection() {}
		private int offset;
		private String description;
		AxisDirection(int offset, String description) { throw new UnsupportedOperationException(); }
		public int offset() { throw new UnsupportedOperationException(); }
		public String getDescription() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Direction.AxisDirection getOpposite() { throw new UnsupportedOperationException(); }
	}
	public enum Type implements Iterable<Direction>, Predicate<Direction> {
		HORIZONTAL, VERTICAL;
		Type() {}
		private Direction[] facingArray;
		private Direction.Axis[] axisArray;
		Type(Direction[] facingArray, Direction.Axis[] axisArray) { throw new UnsupportedOperationException(); }
		public Direction random(Random random) { throw new UnsupportedOperationException(); }
		public Direction.Axis randomAxis(Random random) { throw new UnsupportedOperationException(); }
		public boolean test(Direction direction) { throw new UnsupportedOperationException(); }
		public Iterator<Direction> iterator() { throw new UnsupportedOperationException(); }
		public Stream<Direction> stream() { throw new UnsupportedOperationException(); }
		public List<Direction> getShuffled(Random random) { throw new UnsupportedOperationException(); }
		public int getFacingCount() { throw new UnsupportedOperationException(); }
	}
}
