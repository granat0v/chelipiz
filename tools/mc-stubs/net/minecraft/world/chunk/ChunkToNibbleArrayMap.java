package net.minecraft.world.chunk;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import org.jspecify.annotations.Nullable;

public abstract class ChunkToNibbleArrayMap<M> {
	private static int CACHE_SIZE;
	private long[] cachePositions;
	private ChunkNibbleArray[] cacheArrays;
	private boolean cacheEnabled;
	protected Long2ObjectOpenHashMap<ChunkNibbleArray> arrays;
	public ChunkToNibbleArrayMap(Long2ObjectOpenHashMap<ChunkNibbleArray> arrays) { throw new UnsupportedOperationException(); }
	public abstract M copy();
	public ChunkNibbleArray replaceWithCopy(long pos) { throw new UnsupportedOperationException(); }
	public boolean containsKey(long chunkPos) { throw new UnsupportedOperationException(); }
	public ChunkNibbleArray get(long chunkPos) { throw new UnsupportedOperationException(); }
	public ChunkNibbleArray removeChunk(long chunkPos) { throw new UnsupportedOperationException(); }
	public void put(long pos, ChunkNibbleArray data) { throw new UnsupportedOperationException(); }
	public void clearCache() { throw new UnsupportedOperationException(); }
	public void disableCache() { throw new UnsupportedOperationException(); }
	public ChunkToNibbleArrayMap() {}
}
