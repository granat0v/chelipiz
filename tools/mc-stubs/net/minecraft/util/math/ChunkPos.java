package net.minecraft.util.math;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Util;
import net.minecraft.world.chunk.ChunkGenerationSteps;
import net.minecraft.world.chunk.ChunkStatus;
import org.jspecify.annotations.Nullable;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class ChunkPos {
	private static long LONG_PACK_SHIFT;
	private static long LONG_PACK_MASK;
	private static int REGION_COORD_SHIFT;
	public static int CHUNKS_PER_REGION;
	private static int REGION_COORD_MASK;
	public static int REGION_COORD_MAX;
	private static int GENERATION_AREA_MARGIN;
	public static int MAX_COORDINATE;
	private static int LCG_MULTIPLIER;
	private static int LCG_INCREMENT;
	private static int LCG_HASH_SEED;
	private static int SPIRAL_ITERATOR_SIZE;
	public static long MARKER;
	public static ChunkPos ORIGIN;
	public static Codec<ChunkPos> CODEC;
	public static PacketCodec<ByteBuf, ChunkPos> PACKET_CODEC;
	public int x;
	public int z;
	public ChunkPos(int x, int z) { throw new UnsupportedOperationException(); }
	public ChunkPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public ChunkPos(long pos) { throw new UnsupportedOperationException(); }
	public static ChunkPos fromRegion(int x, int z) { throw new UnsupportedOperationException(); }
	public static ChunkPos fromRegionCenter(int x, int z) { throw new UnsupportedOperationException(); }
	public boolean isWithinGenerationArea() { throw new UnsupportedOperationException(); }
	public static boolean isWithinGenerationArea(int x, int z) { throw new UnsupportedOperationException(); }
	public long toLong() { throw new UnsupportedOperationException(); }
	public static long toLong(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public static long toLong(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static int getPackedX(long pos) { throw new UnsupportedOperationException(); }
	public static int getPackedZ(long pos) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public static int hashCode(int x, int z) { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int getCenterX() { throw new UnsupportedOperationException(); }
	public int getCenterZ() { throw new UnsupportedOperationException(); }
	public int getStartX() { throw new UnsupportedOperationException(); }
	public int getStartZ() { throw new UnsupportedOperationException(); }
	public int getEndX() { throw new UnsupportedOperationException(); }
	public int getEndZ() { throw new UnsupportedOperationException(); }
	public int getRegionX() { throw new UnsupportedOperationException(); }
	public int getRegionZ() { throw new UnsupportedOperationException(); }
	public int getRegionRelativeX() { throw new UnsupportedOperationException(); }
	public int getRegionRelativeZ() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos(int offsetX, int y, int offsetZ) { throw new UnsupportedOperationException(); }
	public int getOffsetX(int offset) { throw new UnsupportedOperationException(); }
	public int getOffsetZ(int offset) { throw new UnsupportedOperationException(); }
	public BlockPos getCenterAtY(int y) { throw new UnsupportedOperationException(); }
	public boolean contains(BlockPos pos) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public BlockPos getStartPos() { throw new UnsupportedOperationException(); }
	public int getChebyshevDistance(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public int getChebyshevDistance(int x, int z) { throw new UnsupportedOperationException(); }
	public int getSquaredDistance(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public int getSquaredDistance(long pos) { throw new UnsupportedOperationException(); }
	private int getSquaredDistance(int x, int z) { throw new UnsupportedOperationException(); }
	public static Stream<ChunkPos> stream(ChunkPos center, int radius) { throw new UnsupportedOperationException(); }
	public static Stream<ChunkPos> stream(ChunkPos pos1, ChunkPos pos2) { throw new UnsupportedOperationException(); }
	public ChunkPos() {}
}
