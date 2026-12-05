package net.minecraft.world.chunk.light;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkProvider;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;

public abstract class ChunkLightProvider<M, S> implements ChunkLightingView {
	public static int MAX_LIGHT_LEVEL;
	protected static int INITIAL_LIGHT_LEVEL;
	protected static long INITIAL_PACKED_INFO;
	private static int BLOCK_POSITIONS_INITIAL_CAPACITY;
	private static int CHUNK_CACHE_SIZE;
	protected static Direction[] DIRECTIONS;
	protected ChunkProvider chunkProvider;
	protected S lightStorage;
	private LongOpenHashSet blockPositionsToCheck;
	private LongArrayFIFOQueue lightDecreaseQueue;
	private LongArrayFIFOQueue lightIncreaseQueue;
	private long[] cachedChunkPositions;
	private LightSourceView[] cachedChunks;
	public ChunkLightProvider(ChunkProvider chunkProvider, S lightStorage) { throw new UnsupportedOperationException(); }
	public static boolean needsLightUpdate(BlockState oldState, BlockState newState) { throw new UnsupportedOperationException(); }
	public static int getRealisticOpacity(BlockState state1, BlockState state2, Direction direction, int opacity2) { throw new UnsupportedOperationException(); }
	public static VoxelShape getOpaqueShape(BlockState state, Direction direction) { throw new UnsupportedOperationException(); }
	protected static boolean isTrivialForLighting(BlockState blockState) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForLighting(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getOpacity(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean shapesCoverFullCube(BlockState source, BlockState target, Direction direction) { throw new UnsupportedOperationException(); }
	protected LightSourceView getChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	private void clearChunkCache() { throw new UnsupportedOperationException(); }
	public void checkBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void enqueueSectionData(long sectionPos, ChunkNibbleArray lightArray) { throw new UnsupportedOperationException(); }
	public void setRetainColumn(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
	public void setSectionStatus(ChunkSectionPos pos, boolean notReady) { throw new UnsupportedOperationException(); }
	public void setColumnEnabled(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
	public int doLightUpdates() { throw new UnsupportedOperationException(); }
	private int processLightIncreaseQueue() { throw new UnsupportedOperationException(); }
	private int processLightDecreaseQueue() { throw new UnsupportedOperationException(); }
	protected void queueLightDecrease(long blockPos, long flags) { throw new UnsupportedOperationException(); }
	protected void queueLightIncrease(long blockPos, long flags) { throw new UnsupportedOperationException(); }
	public boolean hasUpdates() { throw new UnsupportedOperationException(); }
	public ChunkNibbleArray getLightSection(ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	public int getLightLevel(BlockPos pos) { throw new UnsupportedOperationException(); }
	public String displaySectionLevel(long sectionPos) { throw new UnsupportedOperationException(); }
	public LightStorage.Status getStatus(long sectionPos) { throw new UnsupportedOperationException(); }
	protected abstract void checkForLightUpdate(long blockPos);
	protected abstract void propagateLightIncrease(long blockPos, long packed, int lightLevel);
	protected abstract void propagateLightDecrease(long blockPos, long packed);
	public static class PackedInfo {
		private static int DIRECTION_BIT_OFFSET;
		private static int DIRECTION_COUNT;
		private static long LIGHT_LEVEL_MASK;
		private static long DIRECTION_BIT_MASK;
		private static long TRIVIAL_FLAG;
		private static long FORCE_SET_FLAG;
		public static long packWithOneDirectionCleared(int lightLevel, Direction direction) { throw new UnsupportedOperationException(); }
		public static long packWithAllDirectionsSet(int lightLevel) { throw new UnsupportedOperationException(); }
		public static long packWithForce(int lightLevel, boolean trivial) { throw new UnsupportedOperationException(); }
		public static long packWithOneDirectionCleared(int lightLevel, boolean trivial, Direction direction) { throw new UnsupportedOperationException(); }
		public static long packWithRepropagate(int lightLevel, boolean trivial, Direction direction) { throw new UnsupportedOperationException(); }
		public static long packSkyLightPropagation(boolean down, boolean north, boolean south, boolean west, boolean east) { throw new UnsupportedOperationException(); }
		public static int getLightLevel(long packed) { throw new UnsupportedOperationException(); }
		public static boolean isTrivial(long packed) { throw new UnsupportedOperationException(); }
		public static boolean forceSet(long packed) { throw new UnsupportedOperationException(); }
		public static boolean isDirectionBitSet(long packed, Direction direction) { throw new UnsupportedOperationException(); }
		private static long withLightLevel(long packed, int lightLevel) { throw new UnsupportedOperationException(); }
		private static long setDirectionBit(long packed, Direction direction) { throw new UnsupportedOperationException(); }
		private static long clearDirectionBit(long packed, Direction direction) { throw new UnsupportedOperationException(); }
	}
	public ChunkLightProvider() {}
}
