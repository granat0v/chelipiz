package net.minecraft.util.math;

import com.google.common.base.MoreObjects;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class BlockBox {
	private static Logger LOGGER;
	public static Codec<BlockBox> CODEC;
	public static PacketCodec<ByteBuf, BlockBox> PACKET_CODEC;
	private int minX;
	private int minY;
	private int minZ;
	private int maxX;
	private int maxY;
	private int maxZ;
	public BlockBox(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockBox(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public static BlockBox create(Vec3i first, Vec3i second) { throw new UnsupportedOperationException(); }
	public static BlockBox infinite() { throw new UnsupportedOperationException(); }
	public static BlockBox rotated(int x, int y, int z, int offsetX, int offsetY, int offsetZ, int sizeX, int sizeY, int sizeZ, Direction facing) { throw new UnsupportedOperationException(); }
	public Stream<ChunkPos> streamChunkPos() { throw new UnsupportedOperationException(); }
	public boolean intersects(BlockBox other) { throw new UnsupportedOperationException(); }
	public boolean intersectsXZ(int minX, int minZ, int maxX, int maxZ) { throw new UnsupportedOperationException(); }
	public static Optional<BlockBox> encompassPositions(Iterable<BlockPos> positions) { throw new UnsupportedOperationException(); }
	public static Optional<BlockBox> encompass(Iterable<BlockBox> boxes) { throw new UnsupportedOperationException(); }
	public BlockBox encompass(BlockBox box) { throw new UnsupportedOperationException(); }
	public static BlockBox createEncompassing(BlockBox box1, BlockBox box2) { throw new UnsupportedOperationException(); }
	public BlockBox encompass(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockBox move(int dx, int dy, int dz) { throw new UnsupportedOperationException(); }
	public BlockBox move(Vec3i vec) { throw new UnsupportedOperationException(); }
	public BlockBox offset(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public BlockBox expand(int offset) { throw new UnsupportedOperationException(); }
	public BlockBox expand(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public boolean contains(Vec3i pos) { throw new UnsupportedOperationException(); }
	public boolean contains(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public Vec3i getDimensions() { throw new UnsupportedOperationException(); }
	public int getBlockCountX() { throw new UnsupportedOperationException(); }
	public int getBlockCountY() { throw new UnsupportedOperationException(); }
	public int getBlockCountZ() { throw new UnsupportedOperationException(); }
	public BlockPos getCenter() { throw new UnsupportedOperationException(); }
	public void forEachVertex(Consumer<BlockPos> consumer) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public int getMinX() { throw new UnsupportedOperationException(); }
	public int getMinY() { throw new UnsupportedOperationException(); }
	public int getMinZ() { throw new UnsupportedOperationException(); }
	public int getMaxX() { throw new UnsupportedOperationException(); }
	public int getMaxY() { throw new UnsupportedOperationException(); }
	public int getMaxZ() { throw new UnsupportedOperationException(); }
	public BlockBox() {}
}
