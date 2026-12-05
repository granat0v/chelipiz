package net.minecraft.world.chunk.light;

import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;

public class PendingUpdateQueue {
	private int levelCount;
	private LongLinkedOpenHashSet[] pendingIdUpdatesByLevel;
	private int minPendingLevel;
	public PendingUpdateQueue(int levelCount, int expectedLevelSize) { throw new UnsupportedOperationException(); }
	public long dequeue() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void remove(long id, int level, int newLevelCount) { throw new UnsupportedOperationException(); }
	public void enqueue(long id, int level) { throw new UnsupportedOperationException(); }
	private void increaseMinPendingLevel(int maxLevel) { throw new UnsupportedOperationException(); }
	public PendingUpdateQueue() {}
}
