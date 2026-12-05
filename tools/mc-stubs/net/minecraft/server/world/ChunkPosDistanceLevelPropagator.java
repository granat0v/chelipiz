package net.minecraft.server.world;

import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.light.LevelPropagator;

public abstract class ChunkPosDistanceLevelPropagator extends LevelPropagator {
	public ChunkPosDistanceLevelPropagator(int i, int j, int k) { throw new UnsupportedOperationException(); }
	protected boolean isMarker(long id) { throw new UnsupportedOperationException(); }
	protected void propagateLevel(long id, int level, boolean decrease) { throw new UnsupportedOperationException(); }
	protected int recalculateLevel(long id, long excludedId, int maxLevel) { throw new UnsupportedOperationException(); }
	protected int getPropagatedLevel(long sourceId, long targetId, int level) { throw new UnsupportedOperationException(); }
	protected abstract int getInitialLevel(long id);
	public void updateLevel(long chunkPos, int distance, boolean decrease) { throw new UnsupportedOperationException(); }
	public ChunkPosDistanceLevelPropagator() {}
}
