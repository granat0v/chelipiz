package net.minecraft.world.chunk;

import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class DeltaChunkLoadProgress implements ChunkLoadProgress {
	private static int INITIAL_CHUNKS;
	private static int PLAYER_CHUNKS;
	private boolean player;
	private int totalChunks;
	private int previousLoadedChunks;
	private int currentPhaseChunks;
	private float fullyLoadedChunksRatio;
	private float loadProgress;
	public DeltaChunkLoadProgress(boolean player) { throw new UnsupportedOperationException(); }
	public void init(ChunkLoadProgress.Stage stage, int chunks) { throw new UnsupportedOperationException(); }
	private void initPhase(int chunks) { throw new UnsupportedOperationException(); }
	public void progress(ChunkLoadProgress.Stage stage, int fullChunks, int totalChunks) { throw new UnsupportedOperationException(); }
	public void finish(ChunkLoadProgress.Stage stage) { throw new UnsupportedOperationException(); }
	private void finishPhase() { throw new UnsupportedOperationException(); }
	private boolean shouldLoad(ChunkLoadProgress.Stage stage) { throw new UnsupportedOperationException(); }
	private void recalculateLoadProgress() { throw new UnsupportedOperationException(); }
	public float getLoadProgress() { throw new UnsupportedOperationException(); }
	public void initSpawnPos(RegistryKey<World> worldKey, ChunkPos spawnChunk) { throw new UnsupportedOperationException(); }
	public DeltaChunkLoadProgress() {}
}
