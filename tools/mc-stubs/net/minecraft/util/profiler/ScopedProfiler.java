package net.minecraft.util.profiler;

import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public class ScopedProfiler implements AutoCloseable {
	public static ScopedProfiler DUMMY;
	private Profiler wrapped;
	public ScopedProfiler(Profiler wrapped) { throw new UnsupportedOperationException(); }
	public ScopedProfiler addLabel(String label) { throw new UnsupportedOperationException(); }
	public ScopedProfiler addLabel(Supplier<String> labelSupplier) { throw new UnsupportedOperationException(); }
	public ScopedProfiler addValue(long value) { throw new UnsupportedOperationException(); }
	public ScopedProfiler setColor(int color) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ScopedProfiler() {}
}
