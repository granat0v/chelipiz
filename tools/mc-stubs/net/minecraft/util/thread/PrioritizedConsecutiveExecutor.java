package net.minecraft.util.thread;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

public class PrioritizedConsecutiveExecutor extends ConsecutiveExecutor<TaskQueue.PrioritizedTask> {
	public PrioritizedConsecutiveExecutor(int priorityCount, Executor executor, String name) { throw new UnsupportedOperationException(); }
	public TaskQueue.PrioritizedTask createTask(Runnable runnable) { throw new UnsupportedOperationException(); }
	public <Source>CompletableFuture<Source> executeAsync(int priority, Consumer<CompletableFuture<Source>> future) { throw new UnsupportedOperationException(); }
	public PrioritizedConsecutiveExecutor() {}
}
