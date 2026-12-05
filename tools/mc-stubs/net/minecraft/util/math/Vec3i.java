package net.minecraft.util.math;

import com.google.common.base.MoreObjects;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Unmodifiable;
import org.joml.Vector3i;
import java.util.stream.IntStream;

public class Vec3i implements Comparable<Vec3i> {
	public static Codec<Vec3i> CODEC;
	public static PacketCodec<ByteBuf, Vec3i> PACKET_CODEC;
	public static Vec3i ZERO;
	private int x;
	private int y;
	private int z;
	public static Codec<Vec3i> createOffsetCodec(int maxAbsValue) { throw new UnsupportedOperationException(); }
	public Vec3i(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public int compareTo(Vec3i vec3i) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getZ() { throw new UnsupportedOperationException(); }
	protected Vec3i setX(int x) { throw new UnsupportedOperationException(); }
	protected Vec3i setY(int y) { throw new UnsupportedOperationException(); }
	protected Vec3i setZ(int z) { throw new UnsupportedOperationException(); }
	public Vec3i add(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public Vec3i add(Vec3i vec) { throw new UnsupportedOperationException(); }
	public Vec3i subtract(Vec3i vec) { throw new UnsupportedOperationException(); }
	public Vec3i multiply(int scale) { throw new UnsupportedOperationException(); }
	public Vec3i multiply(int scaleX, int scaleY, int scaleZ) { throw new UnsupportedOperationException(); }
	public Vec3i up() { throw new UnsupportedOperationException(); }
	public Vec3i up(int distance) { throw new UnsupportedOperationException(); }
	public Vec3i down() { throw new UnsupportedOperationException(); }
	public Vec3i down(int distance) { throw new UnsupportedOperationException(); }
	public Vec3i north() { throw new UnsupportedOperationException(); }
	public Vec3i north(int distance) { throw new UnsupportedOperationException(); }
	public Vec3i south() { throw new UnsupportedOperationException(); }
	public Vec3i south(int distance) { throw new UnsupportedOperationException(); }
	public Vec3i west() { throw new UnsupportedOperationException(); }
	public Vec3i west(int distance) { throw new UnsupportedOperationException(); }
	public Vec3i east() { throw new UnsupportedOperationException(); }
	public Vec3i east(int distance) { throw new UnsupportedOperationException(); }
	public Vec3i offset(Direction direction) { throw new UnsupportedOperationException(); }
	public Vec3i offset(Direction direction, int distance) { throw new UnsupportedOperationException(); }
	public Vec3i offset(Direction.Axis axis, int distance) { throw new UnsupportedOperationException(); }
	public Vec3i crossProduct(Vec3i vec) { throw new UnsupportedOperationException(); }
	public boolean isWithinDistance(Vec3i vec, double distance) { throw new UnsupportedOperationException(); }
	public boolean isWithinDistance(Position pos, double distance) { throw new UnsupportedOperationException(); }
	public double getSquaredDistance(Vec3i vec) { throw new UnsupportedOperationException(); }
	public double getSquaredDistance(Position pos) { throw new UnsupportedOperationException(); }
	public double getSquaredDistanceFromCenter(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public double getSquaredDistance(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public int getManhattanDistance(Vec3i vec) { throw new UnsupportedOperationException(); }
	public int getChebyshevDistance(Vec3i vec) { throw new UnsupportedOperationException(); }
	public int getComponentAlongAxis(Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public Vector3i asVector3i() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String toShortString() { throw new UnsupportedOperationException(); }
	public Vec3i() {}
}
