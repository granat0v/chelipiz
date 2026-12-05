package net.minecraft.resource;

import com.google.common.base.Stopwatch;
import com.mojang.logging.LogUtils;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import org.slf4j.Logger;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public class ProfiledResourceReload extends SimpleResourceReload<ProfiledResourceReload.Summary> {
	private static Logger LOGGER;
	private Stopwatch reloadTimer;
	public static ResourceReload start(ResourceManager manager, List<ResourceReloader> reloaders, Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage) { throw new UnsupportedOperationException(); }
	public ProfiledResourceReload(List<ResourceReloader> waitingReloaders) { throw new UnsupportedOperationException(); }
	protected CompletableFuture<List<ProfiledResourceReload.Summary>> startAsync(Executor prepareExecutor, Executor applyExecutor, ResourceManager manager, List<ResourceReloader> reloaders, SimpleResourceReload.Factory<ProfiledResourceReload.Summary> factory, CompletableFuture<?> initialStage) { throw new UnsupportedOperationException(); }
	private static Executor getProfiledExecutor(Executor executor, AtomicLong timeAccumulator, AtomicLong counter, String name) { throw new UnsupportedOperationException(); }
	private List<ProfiledResourceReload.Summary> finish(List<ProfiledResourceReload.Summary> summaries) { throw new UnsupportedOperationException(); }
	public record Summary(String name, AtomicLong prepareTimeMs, AtomicLong preparationCount, AtomicLong applyTimeMs, AtomicLong reloadCount) {
	}
	public ProfiledResourceReload() {}
}
