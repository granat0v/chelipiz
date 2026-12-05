package net.minecraft.util.profiler;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.LongSupplier;

public class DebugRecorder implements Recorder {
	public static int MAX_DURATION_IN_SECONDS;
	private static Consumer<Path> globalDumpConsumer;
	private Map<Sampler, List<Deviation>> deviations;
	private TickTimeTracker timeTracker;
	private Executor dumpExecutor;
	private RecordDumper dumper;
	private Consumer<ProfileResult> resultConsumer;
	private Consumer<Path> dumpConsumer;
	private SamplerSource samplerSource;
	private LongSupplier timeGetter;
	private long endTime;
	private int ticks;
	private ReadableProfiler profiler;
	private boolean stopping;
	private Set<Sampler> samplers;
	public DebugRecorder(SamplerSource samplerSource, LongSupplier timeGetter, Executor dumpExecutor, RecordDumper dumper, Consumer<ProfileResult> resultConsumer, Consumer<Path> dumpConsumer) { throw new UnsupportedOperationException(); }
	public static DebugRecorder of(SamplerSource source, LongSupplier timeGetter, Executor dumpExecutor, RecordDumper dumper, Consumer<ProfileResult> resultConsumer, Consumer<Path> dumpConsumer) { throw new UnsupportedOperationException(); }
	public synchronized void stop() { throw new UnsupportedOperationException(); }
	public synchronized void forceStop() { throw new UnsupportedOperationException(); }
	public void startTick() { throw new UnsupportedOperationException(); }
	public void endTick() { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public Profiler getProfiler() { throw new UnsupportedOperationException(); }
	private void checkState() { throw new UnsupportedOperationException(); }
	private void dump(ProfileResult result) { throw new UnsupportedOperationException(); }
	private void forceStop(Collection<Sampler> toStop) { throw new UnsupportedOperationException(); }
	public static void setGlobalDumpConsumer(Consumer<Path> consumer) { throw new UnsupportedOperationException(); }
	public DebugRecorder() {}
}
