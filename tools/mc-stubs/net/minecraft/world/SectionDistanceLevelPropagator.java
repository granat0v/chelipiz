package net.minecraft.world;

import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.light.LevelPropagator;

public abstract class SectionDistanceLevelPropagator extends LevelPropagator {
	public SectionDistanceLevelPropagator(int levelCount, int expectedLevelSize, int expectedTotalSize) { throw new UnsupportedOperationException(); }
	protected void propagateLevel(long id, int level, boolean decrease) { throw new UnsupportedOperationException(); }
	protected int recalculateLevel(long id, long excludedId, int maxLevel) { throw new UnsupportedOperationException(); }
	protected int getPropagatedLevel(long sourceId, long targetId, int level) { throw new UnsupportedOperationException(); }
	protected abstract int getInitialLevel(long id);
	public void update(long id, int level, boolean decrease) { throw new UnsupportedOperationException(); }
	public SectionDistanceLevelPropagator() {}
}
