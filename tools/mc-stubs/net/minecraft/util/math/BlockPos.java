package net.minecraft.util.math;

import com.google.common.collect.AbstractIterator;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import org.apache.commons.lang3.Validate;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Unmodifiable;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class BlockPos extends Vec3i {
	public static Codec<BlockPos> CODEC;
	public static PacketCodec<ByteBuf, BlockPos> PACKET_CODEC;
	public static BlockPos ORIGIN;
	public static int SIZE_BITS_XZ;
	public static int SIZE_BITS_Y;
	private static long BITS_X;
	private static long BITS_Y;
	private static long BITS_Z;
	private static int PACKED_X_OFFSET;
	private static int BIT_SHIFT_Z;
	private static int BIT_SHIFT_X;
	public static int MAX_XZ;
	public BlockPos(int i, int j, int k) { throw new UnsupportedOperationException(); }
	public BlockPos(Vec3i pos) { throw new UnsupportedOperationException(); }
	public static long offset(long value, Direction direction) { throw new UnsupportedOperationException(); }
	public static long add(long value, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static int unpackLongX(long packedPos) { throw new UnsupportedOperationException(); }
	public static int unpackLongY(long packedPos) { throw new UnsupportedOperationException(); }
	public static int unpackLongZ(long packedPos) { throw new UnsupportedOperationException(); }
	public static BlockPos fromLong(long packedPos) { throw new UnsupportedOperationException(); }
	public static BlockPos ofFloored(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static BlockPos ofFloored(Position pos) { throw new UnsupportedOperationException(); }
	public static BlockPos min(BlockPos a, BlockPos b) { throw new UnsupportedOperationException(); }
	public static BlockPos max(BlockPos a, BlockPos b) { throw new UnsupportedOperationException(); }
	public long asLong() { throw new UnsupportedOperationException(); }
	public static long asLong(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static long removeChunkSectionLocalY(long y) { throw new UnsupportedOperationException(); }
	public BlockPos add(int i, int j, int k) { throw new UnsupportedOperationException(); }
	public Vec3d toCenterPos() { throw new UnsupportedOperationException(); }
	public Vec3d toBottomCenterPos() { throw new UnsupportedOperationException(); }
	public BlockPos add(Vec3i vec3i) { throw new UnsupportedOperationException(); }
	public BlockPos subtract(Vec3i vec3i) { throw new UnsupportedOperationException(); }
	public BlockPos multiply(int i) { throw new UnsupportedOperationException(); }
	public BlockPos up() { throw new UnsupportedOperationException(); }
	public BlockPos up(int distance) { throw new UnsupportedOperationException(); }
	public BlockPos down() { throw new UnsupportedOperationException(); }
	public BlockPos down(int i) { throw new UnsupportedOperationException(); }
	public BlockPos north() { throw new UnsupportedOperationException(); }
	public BlockPos north(int distance) { throw new UnsupportedOperationException(); }
	public BlockPos south() { throw new UnsupportedOperationException(); }
	public BlockPos south(int distance) { throw new UnsupportedOperationException(); }
	public BlockPos west() { throw new UnsupportedOperationException(); }
	public BlockPos west(int distance) { throw new UnsupportedOperationException(); }
	public BlockPos east() { throw new UnsupportedOperationException(); }
	public BlockPos east(int distance) { throw new UnsupportedOperationException(); }
	public BlockPos offset(Direction direction) { throw new UnsupportedOperationException(); }
	public BlockPos offset(Direction direction, int i) { throw new UnsupportedOperationException(); }
	public BlockPos offset(Direction.Axis axis, int i) { throw new UnsupportedOperationException(); }
	public BlockPos rotate(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public BlockPos crossProduct(Vec3i pos) { throw new UnsupportedOperationException(); }
	public BlockPos withY(int y) { throw new UnsupportedOperationException(); }
	public BlockPos toImmutable() { throw new UnsupportedOperationException(); }
	public BlockPos.Mutable mutableCopy() { throw new UnsupportedOperationException(); }
	public Vec3d clampToWithin(Vec3d pos) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterateRandomly(Random random, int count, BlockPos around, int range) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> streamSouthEastSquare(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterateRandomly(Random random, int count, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterateOutwards(BlockPos center, int rangeX, int rangeY, int rangeZ) { throw new UnsupportedOperationException(); }
	public static Optional<BlockPos> findClosest(BlockPos pos, int horizontalRange, int verticalRange, Predicate<BlockPos> condition) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> streamOutwards(BlockPos center, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterate(Box box) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterate(BlockPos start, BlockPos end) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> stream(BlockPos start, BlockPos end) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> stream(BlockBox box) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> stream(Box box) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> stream(int startX, int startY, int startZ, int endX, int endY, int endZ) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterate(int startX, int startY, int startZ, int endX, int endY, int endZ) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos.Mutable> iterateInSquare(BlockPos center, int radius, Direction firstDirection, Direction secondDirection) { throw new UnsupportedOperationException(); }
	public static int iterateRecursively(BlockPos pos, int maxDepth, int maxIterations, BiConsumer<BlockPos, Consumer<BlockPos>> nextQueuer, Function<BlockPos, BlockPos.IterationState> callback) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterateCollisionOrder(Box bounds, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterateCollisionOrder(BlockPos start, BlockPos end, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public static Iterable<BlockPos> iterateCollisionOrder(int x1, int y1, int z1, int x2, int y2, int z2, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public static enum IterationState {
		ACCEPT, SKIP, STOP;
	}
	public static class Mutable extends BlockPos {
		public Mutable() { throw new UnsupportedOperationException(); }
		public Mutable(int i, int j, int k) { throw new UnsupportedOperationException(); }
		public Mutable(double x, double y, double z) { throw new UnsupportedOperationException(); }
		public BlockPos add(int i, int j, int k) { throw new UnsupportedOperationException(); }
		public BlockPos multiply(int i) { throw new UnsupportedOperationException(); }
		public BlockPos offset(Direction direction, int i) { throw new UnsupportedOperationException(); }
		public BlockPos offset(Direction.Axis axis, int i) { throw new UnsupportedOperationException(); }
		public BlockPos rotate(BlockRotation rotation) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(double x, double y, double z) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(Vec3i pos) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(long pos) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(AxisCycleDirection axis, int x, int y, int z) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(Vec3i pos, Direction direction) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(Vec3i pos, int x, int y, int z) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable set(Vec3i vec1, Vec3i vec2) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable move(Direction direction) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable move(Direction direction, int distance) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable move(int dx, int dy, int dz) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable move(Vec3i vec) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable clamp(Direction.Axis axis, int min, int max) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable setX(int i) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable setY(int i) { throw new UnsupportedOperationException(); }
		public BlockPos.Mutable setZ(int i) { throw new UnsupportedOperationException(); }
		public BlockPos toImmutable() { throw new UnsupportedOperationException(); }
	}
	public BlockPos() {}
}
