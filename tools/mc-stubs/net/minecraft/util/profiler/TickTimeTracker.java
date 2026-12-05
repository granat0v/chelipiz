package net.minecraft.util.profiler;

import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class TickTimeTracker {
	private LongSupplier timeGetter;
	private IntSupplier tickGetter;
	private BooleanSupplier timeoutDisabled;
	private ReadableProfiler profiler;
	public TickTimeTracker(LongSupplier timeGetter, IntSupplier tickGetter, BooleanSupplier timeoutDisabled) { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public void disable() { throw new UnsupportedOperationException(); }
	public void enable() { throw new UnsupportedOperationException(); }
	public Profiler getProfiler() { throw new UnsupportedOperationException(); }
	public ProfileResult getResult() { throw new UnsupportedOperationException(); }
	public TickTimeTracker() {}
}
