package net.minecraft.server.world;

import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.util.Unit;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.thread.PrioritizedConsecutiveExecutor;
import net.minecraft.util.thread.TaskExecutor;
import net.minecraft.util.thread.TaskQueue;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public class ChunkTaskScheduler implements ChunkHolder.LevelUpdateListener, AutoCloseable {
	public static int LEVELS;
	private static Logger LOGGER;
	private LevelPrioritizedQueue queue;
	private TaskExecutor<Runnable> executor;
	private PrioritizedConsecutiveExecutor dispatcher;
	protected boolean pollOnUpdate;
	public ChunkTaskScheduler(TaskExecutor<Runnable> executor, Executor dispatchExecutor) { throw new UnsupportedOperationException(); }
	public boolean shouldDelayShutdown() { throw new UnsupportedOperationException(); }
	public void updateLevel(ChunkPos pos, IntSupplier levelGetter, int targetLevel, IntConsumer levelSetter) { throw new UnsupportedOperationException(); }
	public void remove(long pos, Runnable callback, boolean removeElement) { throw new UnsupportedOperationException(); }
	public void add(Runnable runnable, long pos, IntSupplier levelGetter) { throw new UnsupportedOperationException(); }
	protected void pollTask() { throw new UnsupportedOperationException(); }
	protected void schedule(LevelPrioritizedQueue.Entry entry) { throw new UnsupportedOperationException(); }
	protected void onRemove(long chunkPos) { throw new UnsupportedOperationException(); }
	protected LevelPrioritizedQueue.Entry poll() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ChunkTaskScheduler() {}
}
