package net.minecraft.server.world;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.util.math.ChunkPos;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.IntStream;

public class LevelPrioritizedQueue {
	public static int LEVEL_COUNT;
	private List<Long2ObjectLinkedOpenHashMap<List<Runnable>>> values;
	private int topPriority;
	private String name;
	public LevelPrioritizedQueue(String name) { throw new UnsupportedOperationException(); }
	protected void updateLevel(int fromLevel, ChunkPos pos, int toLevel) { throw new UnsupportedOperationException(); }
	protected void add(Runnable task, long pos, int level) { throw new UnsupportedOperationException(); }
	protected void remove(long pos, boolean removeElement) { throw new UnsupportedOperationException(); }
	public LevelPrioritizedQueue.Entry poll() { throw new UnsupportedOperationException(); }
	public boolean hasQueuedElement() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public record Entry(long chunkPos, List<Runnable> tasks) {
	}
	public LevelPrioritizedQueue() {}
}
