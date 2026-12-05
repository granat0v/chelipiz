package net.minecraft.util.profiler;

import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSet.Builder;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.util.SystemDetails;
import net.minecraft.util.thread.ExecutorSampling;
import org.slf4j.Logger;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.stream.IntStream;

public class ServerSamplerSource implements SamplerSource {
	private static Logger LOGGER;
	private static long CPU_REFRESH_INTERVAL_MS;
	private Set<Sampler> samplers;
	private SamplerFactory factory;
	public ServerSamplerSource(LongSupplier nanoTimeSupplier, boolean includeSystem) { throw new UnsupportedOperationException(); }
	public static Set<Sampler> createSystemSamplers() { throw new UnsupportedOperationException(); }
	public Set<Sampler> getSamplers(Supplier<ReadableProfiler> profilerSupplier) { throw new UnsupportedOperationException(); }
	public static Sampler createTickTimeTracker(LongSupplier nanoTimeSupplier) { throw new UnsupportedOperationException(); }
	static class CpuUsageFetcher {
		private SystemInfo systemInfo;
		private CentralProcessor processor;
		public int logicalProcessorCount;
		private long[][] loadTicks;
		private double[] loadBetweenTicks;
		private long lastCheckTime;
		public double getCpuUsage(int index) { throw new UnsupportedOperationException(); }
	}
	public ServerSamplerSource() {}
}
