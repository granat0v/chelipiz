package net.minecraft.resource;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public interface ResourceReloader {
	CompletableFuture<Void> reload(ResourceReloader.Store store, Executor prepareExecutor, ResourceReloader.Synchronizer reloadSynchronizer, Executor applyExecutor);
	default void prepareSharedState(ResourceReloader.Store store) { throw new UnsupportedOperationException(); }
	default String getName() { throw new UnsupportedOperationException(); }
	final class Key<T> {
	}
	final class Store {
		private ResourceManager resourceManager;
		private Map<ResourceReloader.Key<?>, Object> store;
		public Store(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
		public ResourceManager getResourceManager() { throw new UnsupportedOperationException(); }
		public <T>void put(ResourceReloader.Key<T> key, T value) { throw new UnsupportedOperationException(); }
		public <T>T getOrThrow(ResourceReloader.Key<T> key) { throw new UnsupportedOperationException(); }
		public Store() {}
	}
	interface Synchronizer {
		<T>CompletableFuture<T> whenPrepared(T preparedObject);
	}
}
