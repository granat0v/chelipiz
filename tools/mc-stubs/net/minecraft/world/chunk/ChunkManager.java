package net.minecraft.world.chunk;

import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.light.LightSourceView;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.util.function.BooleanSupplier;

public abstract class ChunkManager implements ChunkProvider, AutoCloseable {
	public WorldChunk getWorldChunk(int chunkX, int chunkZ, boolean create) { throw new UnsupportedOperationException(); }
	public WorldChunk getWorldChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public LightSourceView getChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public boolean isChunkLoaded(int x, int z) { throw new UnsupportedOperationException(); }
	public abstract Chunk getChunk(int x, int z, ChunkStatus leastStatus, boolean create);
	public abstract void tick(BooleanSupplier shouldKeepTicking, boolean tickChunks);
	public void onSectionStatusChanged(int x, int sectionY, int z, boolean previouslyEmpty) { throw new UnsupportedOperationException(); }
	public abstract String getDebugString();
	public abstract int getLoadedChunkCount();
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public abstract LightingProvider getLightingProvider();
	public void setMobSpawnOptions(boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	public boolean setChunkForced(ChunkPos pos, boolean forced) { throw new UnsupportedOperationException(); }
	public LongSet getForcedChunks() { throw new UnsupportedOperationException(); }
}
