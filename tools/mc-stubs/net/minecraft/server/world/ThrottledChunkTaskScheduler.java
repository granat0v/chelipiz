package net.minecraft.server.world;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.thread.TaskExecutor;
import org.jspecify.annotations.Nullable;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

public class ThrottledChunkTaskScheduler extends ChunkTaskScheduler {
	private LongSet chunks;
	private int maxConcurrentChunks;
	private String name;
	public ThrottledChunkTaskScheduler(TaskExecutor<Runnable> executor, Executor dispatchExecutor, int maxConcurrentChunks) { throw new UnsupportedOperationException(); }
	protected void onRemove(long chunkPos) { throw new UnsupportedOperationException(); }
	protected LevelPrioritizedQueue.Entry poll() { throw new UnsupportedOperationException(); }
	protected void schedule(LevelPrioritizedQueue.Entry entry) { throw new UnsupportedOperationException(); }
	public String toDumpString() { throw new UnsupportedOperationException(); }
	public ThrottledChunkTaskScheduler() {}
}
