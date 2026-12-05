package net.minecraft.util;

import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.util.profiler.DummyProfiler;
import net.minecraft.util.profiler.ProfileResult;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.ProfilerSystem;
import net.minecraft.util.profiler.ReadableProfiler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.util.function.LongSupplier;

public class TickDurationMonitor {
	private static Logger LOGGER;
	private LongSupplier timeGetter;
	private long overtime;
	private File tickResultsDirectory;
	private int tickCount;
	private ReadableProfiler profiler;
	public TickDurationMonitor(LongSupplier timeGetter, String filename, long overtime) { throw new UnsupportedOperationException(); }
	public Profiler nextProfiler() { throw new UnsupportedOperationException(); }
	public void endTick() { throw new UnsupportedOperationException(); }
	public static TickDurationMonitor create(String name) { throw new UnsupportedOperationException(); }
	public static Profiler tickProfiler(Profiler profiler, TickDurationMonitor monitor) { throw new UnsupportedOperationException(); }
	public TickDurationMonitor() {}
}
