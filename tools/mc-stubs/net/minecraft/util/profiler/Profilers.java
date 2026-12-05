package net.minecraft.util.profiler;

import com.mojang.jtracy.TracyClient;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public final class Profilers {
	private static ThreadLocal<TracyProfiler> TRACY_PROFILER;
	private static ThreadLocal< Profiler> BUILTIN_PROFILER;
	private static AtomicInteger ACTIVE_BUILTIN_PROFILER_COUNT;
	public Profilers() { throw new UnsupportedOperationException(); }
	public static Profilers.Scoped using(Profiler profiler) { throw new UnsupportedOperationException(); }
	private static void activate(Profiler profiler) { throw new UnsupportedOperationException(); }
	private static void deactivate() { throw new UnsupportedOperationException(); }
	private static Profiler union(Profiler builtinProfiler) { throw new UnsupportedOperationException(); }
	public static Profiler get() { throw new UnsupportedOperationException(); }
	private static Profiler getDefault() { throw new UnsupportedOperationException(); }
	public interface Scoped extends AutoCloseable {
		void close();
	}
}
