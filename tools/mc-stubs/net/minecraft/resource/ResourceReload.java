package net.minecraft.resource;

import java.util.concurrent.CompletableFuture;

public interface ResourceReload {
	CompletableFuture<?> whenComplete();
	float getProgress();
	default boolean isComplete() { throw new UnsupportedOperationException(); }
	default void throwException() { throw new UnsupportedOperationException(); }
}
