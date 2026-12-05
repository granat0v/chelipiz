package net.minecraft.resource;

import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public abstract class SinglePreparationResourceReloader<T> implements ResourceReloader {
	public final CompletableFuture<Void> reload(ResourceReloader.Store store, Executor prepareExecutor, ResourceReloader.Synchronizer synchronizer, Executor applyExecutor) { throw new UnsupportedOperationException(); }
	protected abstract T prepare(ResourceManager manager, Profiler profiler);
	protected abstract void apply(T prepared, ResourceManager manager, Profiler profiler);
}
