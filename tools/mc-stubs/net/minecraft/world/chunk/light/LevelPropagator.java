package net.minecraft.world.chunk.light;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;
import net.minecraft.util.math.MathHelper;
import java.util.function.LongPredicate;

public abstract class LevelPropagator {
	public static long REMOVED_LEVEL;
	private static int MAX_LEVEL;
	protected int levelCount;
	private PendingUpdateQueue pendingUpdateQueue;
	private Long2ByteMap pendingUpdates;
	private boolean hasPendingUpdates;
	public LevelPropagator(int levelCount, int expectedLevelSize, int expectedTotalSize) { throw new UnsupportedOperationException(); }
	protected void removePendingUpdate(long id) { throw new UnsupportedOperationException(); }
	public void removePendingUpdateIf(LongPredicate predicate) { throw new UnsupportedOperationException(); }
	private int calculateLevel(int a, int b) { throw new UnsupportedOperationException(); }
	protected void resetLevel(long id) { throw new UnsupportedOperationException(); }
	protected void updateLevel(long sourceId, long id, int level, boolean decrease) { throw new UnsupportedOperationException(); }
	private void updateLevel(long sourceId, long id, int level, int currentLevel, int pendingLevel, boolean decrease) { throw new UnsupportedOperationException(); }
	protected final void propagateLevel(long sourceId, long targetId, int level, boolean decrease) { throw new UnsupportedOperationException(); }
	protected final boolean hasPendingUpdates() { throw new UnsupportedOperationException(); }
	protected final int applyPendingUpdates(int maxSteps) { throw new UnsupportedOperationException(); }
	public int getPendingUpdateCount() { throw new UnsupportedOperationException(); }
	protected boolean isMarker(long id) { throw new UnsupportedOperationException(); }
	protected abstract int recalculateLevel(long id, long excludedId, int maxLevel);
	protected abstract void propagateLevel(long id, int level, boolean decrease);
	protected abstract int getLevel(long id);
	protected abstract void setLevel(long id, int level);
	protected abstract int getPropagatedLevel(long sourceId, long targetId, int level);
	public LevelPropagator() {}
}
