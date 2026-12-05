package net.minecraft.util.profiler;

import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import java.util.Set;
import java.util.function.Supplier;

public class DummyProfiler implements ReadableProfiler {
	public static DummyProfiler INSTANCE;
	public DummyProfiler() { throw new UnsupportedOperationException(); }
	public void startTick() { throw new UnsupportedOperationException(); }
	public void endTick() { throw new UnsupportedOperationException(); }
	public void push(String location) { throw new UnsupportedOperationException(); }
	public void push(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
	public void markSampleType(SampleType type) { throw new UnsupportedOperationException(); }
	public void pop() { throw new UnsupportedOperationException(); }
	public void swap(String location) { throw new UnsupportedOperationException(); }
	public void swap(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
	public ScopedProfiler scoped(String name) { throw new UnsupportedOperationException(); }
	public ScopedProfiler scoped(Supplier<String> nameSupplier) { throw new UnsupportedOperationException(); }
	public void visit(String marker, int num) { throw new UnsupportedOperationException(); }
	public void visit(Supplier<String> markerGetter, int num) { throw new UnsupportedOperationException(); }
	public ProfileResult getResult() { throw new UnsupportedOperationException(); }
	public ProfilerSystem.LocatedInfo getInfo(String name) { throw new UnsupportedOperationException(); }
	public Set<Pair<String, SampleType>> getSampleTargets() { throw new UnsupportedOperationException(); }
}
