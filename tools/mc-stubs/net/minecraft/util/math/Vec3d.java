package net.minecraft.util.math;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import java.util.EnumSet;
import java.util.List;

public class Vec3d implements Position {
	public static Codec<Vec3d> CODEC;
	public static PacketCodec<ByteBuf, Vec3d> PACKET_CODEC;
	public static Vec3d ZERO;
	public static Vec3d X;
	public static Vec3d Y;
	public static Vec3d Z;
	public double x;
	public double y;
	public double z;
	public static Vec3d of(Vec3i vec) { throw new UnsupportedOperationException(); }
	public static Vec3d add(Vec3i vec, double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	public static Vec3d ofCenter(Vec3i vec) { throw new UnsupportedOperationException(); }
	public static Vec3d ofBottomCenter(Vec3i vec) { throw new UnsupportedOperationException(); }
	public static Vec3d ofCenter(Vec3i vec, double deltaY) { throw new UnsupportedOperationException(); }
	public Vec3d(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Vec3d(Vector3fc vec) { throw new UnsupportedOperationException(); }
	public Vec3d(Vec3i vec) { throw new UnsupportedOperationException(); }
	public Vec3d relativize(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d normalize() { throw new UnsupportedOperationException(); }
	public double dotProduct(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d crossProduct(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d subtract(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d subtract(double value) { throw new UnsupportedOperationException(); }
	public Vec3d subtract(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Vec3d add(double value) { throw new UnsupportedOperationException(); }
	public Vec3d add(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d add(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public boolean isInRange(Position pos, double radius) { throw new UnsupportedOperationException(); }
	public double distanceTo(Vec3d vec) { throw new UnsupportedOperationException(); }
	public double squaredDistanceTo(Vec3d vec) { throw new UnsupportedOperationException(); }
	public double squaredDistanceTo(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public boolean isWithinRangeOf(Vec3d vec, double horizontalRange, double verticalRange) { throw new UnsupportedOperationException(); }
	public Vec3d multiply(double value) { throw new UnsupportedOperationException(); }
	public Vec3d negate() { throw new UnsupportedOperationException(); }
	public Vec3d multiply(Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d multiply(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Vec3d getHorizontal() { throw new UnsupportedOperationException(); }
	public Vec3d addRandom(Random random, float multiplier) { throw new UnsupportedOperationException(); }
	public Vec3d addHorizontalRandom(Random random, float multiplier) { throw new UnsupportedOperationException(); }
	public double length() { throw new UnsupportedOperationException(); }
	public double lengthSquared() { throw new UnsupportedOperationException(); }
	public double horizontalLength() { throw new UnsupportedOperationException(); }
	public double horizontalLengthSquared() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Vec3d lerp(Vec3d to, double delta) { throw new UnsupportedOperationException(); }
	public Vec3d rotateX(float angle) { throw new UnsupportedOperationException(); }
	public Vec3d rotateY(float angle) { throw new UnsupportedOperationException(); }
	public Vec3d rotateZ(float angle) { throw new UnsupportedOperationException(); }
	public Vec3d rotateYClockwise() { throw new UnsupportedOperationException(); }
	public static Vec3d fromPolar(Vec2f polar) { throw new UnsupportedOperationException(); }
	public static Vec3d fromPolar(float pitch, float yaw) { throw new UnsupportedOperationException(); }
	public Vec2f getYawAndPitch() { throw new UnsupportedOperationException(); }
	public Vec3d floorAlongAxes(EnumSet<Direction.Axis> axes) { throw new UnsupportedOperationException(); }
	public double getComponentAlongAxis(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Vec3d withAxis(Direction.Axis axis, double value) { throw new UnsupportedOperationException(); }
	public Vec3d offset(Direction direction, double value) { throw new UnsupportedOperationException(); }
	public final double getX() { throw new UnsupportedOperationException(); }
	public final double getY() { throw new UnsupportedOperationException(); }
	public final double getZ() { throw new UnsupportedOperationException(); }
	public Vector3f toVector3f() { throw new UnsupportedOperationException(); }
	public Vec3d projectOnto(Vec3d vec) { throw new UnsupportedOperationException(); }
	public static Vec3d transformLocalPos(Vec2f rotation, Vec3d vec) { throw new UnsupportedOperationException(); }
	public Vec3d transformLocalPos(Vec3d vec) { throw new UnsupportedOperationException(); }
	public boolean isFinite() { throw new UnsupportedOperationException(); }
	public Vec3d() {}
}
