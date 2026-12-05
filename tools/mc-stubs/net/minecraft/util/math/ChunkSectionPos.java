package net.minecraft.util.math;

import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.longs.LongConsumer;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.CuboidBlockIterator;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.entity.EntityLike;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class ChunkSectionPos extends Vec3i {
	public static int SECTION_COORD_BITS;
	public static int SECTION_SIZE;
	public static int LOCAL_COORD_MASK;
	public static int SECTION_HALF_SIZE;
	public static int LOCAL_COORD_MAX;
	private static int PACKED_X_BITS;
	private static int PACKED_Y_BITS;
	private static int PACKED_Z_BITS;
	private static long PACKED_X_MASK;
	private static long PACKED_Y_MASK;
	private static long PACKED_Z_MASK;
	private static int PACKED_X_SHIFT;
	private static int PACKED_Y_SHIFT;
	private static int PACKED_Z_SHIFT;
	private static int LOCAL_X_SHIFT;
	private static int LOCAL_Y_SHIFT;
	private static int LOCAL_Z_SHIFT;
	public static PacketCodec<ByteBuf, ChunkSectionPos> PACKET_CODEC;
	public ChunkSectionPos(int i, int j, int k) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos from(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos from(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos from(ChunkPos chunkPos, int y) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos from(EntityLike entity) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos from(Position pos) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos from(long packed) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos from(Chunk chunk) { throw new UnsupportedOperationException(); }
	public static long offset(long packed, Direction direction) { throw new UnsupportedOperationException(); }
	public static long offset(long packed, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static int getSectionCoord(double coord) { throw new UnsupportedOperationException(); }
	public static int getSectionCoord(int coord) { throw new UnsupportedOperationException(); }
	public static int getSectionCoordFloored(double coord) { throw new UnsupportedOperationException(); }
	public static int getLocalCoord(int coord) { throw new UnsupportedOperationException(); }
	public static short packLocal(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static int unpackLocalX(short packedLocalPos) { throw new UnsupportedOperationException(); }
	public static int unpackLocalY(short packedLocalPos) { throw new UnsupportedOperationException(); }
	public static int unpackLocalZ(short packedLocalPos) { throw new UnsupportedOperationException(); }
	public int unpackBlockX(short packedLocalPos) { throw new UnsupportedOperationException(); }
	public int unpackBlockY(short packedLocalPos) { throw new UnsupportedOperationException(); }
	public int unpackBlockZ(short packedLocalPos) { throw new UnsupportedOperationException(); }
	public BlockPos unpackBlockPos(short packedLocalPos) { throw new UnsupportedOperationException(); }
	public static int getBlockCoord(int sectionCoord) { throw new UnsupportedOperationException(); }
	public static int getOffsetPos(int chunkCoord, int offset) { throw new UnsupportedOperationException(); }
	public static int unpackX(long packed) { throw new UnsupportedOperationException(); }
	public static int unpackY(long packed) { throw new UnsupportedOperationException(); }
	public static int unpackZ(long packed) { throw new UnsupportedOperationException(); }
	public int getSectionX() { throw new UnsupportedOperationException(); }
	public int getSectionY() { throw new UnsupportedOperationException(); }
	public int getSectionZ() { throw new UnsupportedOperationException(); }
	public int getMinX() { throw new UnsupportedOperationException(); }
	public int getMinY() { throw new UnsupportedOperationException(); }
	public int getMinZ() { throw new UnsupportedOperationException(); }
	public int getMaxX() { throw new UnsupportedOperationException(); }
	public int getMaxY() { throw new UnsupportedOperationException(); }
	public int getMaxZ() { throw new UnsupportedOperationException(); }
	public static long fromBlockPos(long blockPos) { throw new UnsupportedOperationException(); }
	public static long withZeroY(int x, int z) { throw new UnsupportedOperationException(); }
	public static long withZeroY(long pos) { throw new UnsupportedOperationException(); }
	public static long toChunkPos(long sectionPos) { throw new UnsupportedOperationException(); }
	public BlockPos getMinPos() { throw new UnsupportedOperationException(); }
	public BlockPos getCenterPos() { throw new UnsupportedOperationException(); }
	public ChunkPos toChunkPos() { throw new UnsupportedOperationException(); }
	public static long toLong(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static long asLong(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public long asLong() { throw new UnsupportedOperationException(); }
	public ChunkSectionPos add(int i, int j, int k) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> streamBlocks() { throw new UnsupportedOperationException(); }
	public static Stream<ChunkSectionPos> stream(ChunkSectionPos center, int radius) { throw new UnsupportedOperationException(); }
	public static Stream<ChunkSectionPos> stream(ChunkPos center, int radius, int minY, int maxY) { throw new UnsupportedOperationException(); }
	public static Stream<ChunkSectionPos> stream(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public static void forEachChunkSectionAround(BlockPos pos, LongConsumer consumer) { throw new UnsupportedOperationException(); }
	public static void forEachChunkSectionAround(long pos, LongConsumer consumer) { throw new UnsupportedOperationException(); }
	public static void forEachChunkSectionAround(int x, int y, int z, LongConsumer consumer) { throw new UnsupportedOperationException(); }
	public ChunkSectionPos() {}
}
