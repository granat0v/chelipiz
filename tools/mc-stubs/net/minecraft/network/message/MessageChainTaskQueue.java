package net.minecraft.network.message;

import com.mojang.logging.LogUtils;
import net.minecraft.util.thread.FutureQueue;
import org.slf4j.Logger;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

public class MessageChainTaskQueue implements FutureQueue, AutoCloseable {
	private static Logger LOGGER;
	private CompletableFuture<?> current;
	private Executor executor;
	private boolean closed;
	public MessageChainTaskQueue(Executor executor) { throw new UnsupportedOperationException(); }
	public <T>void append(CompletableFuture<T> completableFuture, Consumer<T> consumer) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public MessageChainTaskQueue() {}
}
