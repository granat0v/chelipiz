package net.minecraft.util.thread;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

public interface TaskExecutor<R> extends AutoCloseable {
	String getName();
	void send(R runnable);
	default void close() { throw new UnsupportedOperationException(); }
	R createTask(Runnable runnable);
	default <Source>CompletableFuture<Source> executeAsync(Consumer<CompletableFuture<Source>> future) { throw new UnsupportedOperationException(); }
	static TaskExecutor<Runnable> of(String name, Executor executor) { throw new UnsupportedOperationException(); }
}
