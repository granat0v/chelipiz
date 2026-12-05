package net.minecraft.util.thread;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

public interface FutureQueue {
	public static final Logger LOGGER = null;
	static FutureQueue immediate(Executor executor) { throw new UnsupportedOperationException(); }
	default void append(Runnable callback) { throw new UnsupportedOperationException(); }
	<T>void append(CompletableFuture<T> future, Consumer<T> callback);
}
