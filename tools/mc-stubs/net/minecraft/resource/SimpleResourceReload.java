package net.minecraft.resource;

import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public class SimpleResourceReload<S> implements ResourceReload {
	private static int PHASE_WEIGHT;
	private static int RELOADER_WEIGHT;
	public CompletableFuture<Unit> prepareStageFuture;
	private CompletableFuture<List<S>> applyStageFuture;
	public Set<ResourceReloader> waitingReloaders;
	private int reloaderCount;
	private AtomicInteger toPrepareCount;
	private AtomicInteger preparedCount;
	private AtomicInteger toApplyCount;
	private AtomicInteger appliedCount;
	public static ResourceReload create(ResourceManager manager, List<ResourceReloader> reloaders, Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage) { throw new UnsupportedOperationException(); }
	public static ResourceReload start(ResourceManager manager, List<ResourceReloader> reloaders, Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage, boolean profiled) { throw new UnsupportedOperationException(); }
	public SimpleResourceReload(List<ResourceReloader> waitingReloaders) { throw new UnsupportedOperationException(); }
	protected void start(Executor prepareExecutor, Executor applyExecutor, ResourceManager manager, List<ResourceReloader> reloaders, SimpleResourceReload.Factory<S> factory, CompletableFuture<?> initialStage) { throw new UnsupportedOperationException(); }
	protected CompletableFuture<List<S>> startAsync(Executor prepareExecutor, Executor applyExecutor, ResourceManager manager, List<ResourceReloader> reloaders, SimpleResourceReload.Factory<S> factory, CompletableFuture<?> initialStage) { throw new UnsupportedOperationException(); }
	private ResourceReloader.Synchronizer createSynchronizer(ResourceReloader reloader, CompletableFuture<?> barrier, Executor applyExecutor) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> whenComplete() { throw new UnsupportedOperationException(); }
	public float getProgress() { throw new UnsupportedOperationException(); }
	private static int toWeighted(int prepare, int apply, int reloaders) { throw new UnsupportedOperationException(); }
	protected interface Factory<S> {
		public static final Factory<Void> SIMPLE = null;
		CompletableFuture<S> create(ResourceReloader.Store store, ResourceReloader.Synchronizer reloadSynchronizer, ResourceReloader reloader, Executor prepareExecutor, Executor applyExecutor);
	}
	public SimpleResourceReload() {}
}
