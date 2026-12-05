package net.minecraft.resource;

import net.minecraft.util.Unit;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public interface SynchronousResourceReloader extends ResourceReloader {
	default CompletableFuture<Void> reload(ResourceReloader.Store store, Executor prepareExecutor, ResourceReloader.Synchronizer synchronizer, Executor applyExecutor) { throw new UnsupportedOperationException(); }
	void reload(ResourceManager manager);
}
