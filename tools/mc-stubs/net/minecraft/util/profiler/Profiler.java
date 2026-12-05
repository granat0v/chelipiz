package net.minecraft.util.profiler;

import java.util.function.Supplier;

public interface Profiler {
	public static final String ROOT_NAME = null;
	void startTick();
	void endTick();
	void push(String location);
	void push(Supplier<String> locationGetter);
	void pop();
	void swap(String location);
	void swap(Supplier<String> locationGetter);
	default void addZoneText(String label) { throw new UnsupportedOperationException(); }
	default void addZoneValue(long value) { throw new UnsupportedOperationException(); }
	default void setZoneColor(int color) { throw new UnsupportedOperationException(); }
	default ScopedProfiler scoped(String name) { throw new UnsupportedOperationException(); }
	default ScopedProfiler scoped(Supplier<String> nameSupplier) { throw new UnsupportedOperationException(); }
	void markSampleType(SampleType type);
	default void visit(String marker) { throw new UnsupportedOperationException(); }
	void visit(String marker, int num);
	default void visit(Supplier<String> markerGetter) { throw new UnsupportedOperationException(); }
	void visit(Supplier<String> markerGetter, int num);
	static Profiler union(Profiler first, Profiler second) { throw new UnsupportedOperationException(); }
	class UnionProfiler implements Profiler {
		private Profiler first;
		private Profiler second;
		public UnionProfiler(Profiler first, Profiler second) { throw new UnsupportedOperationException(); }
		public void startTick() { throw new UnsupportedOperationException(); }
		public void endTick() { throw new UnsupportedOperationException(); }
		public void push(String location) { throw new UnsupportedOperationException(); }
		public void push(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
		public void markSampleType(SampleType type) { throw new UnsupportedOperationException(); }
		public void pop() { throw new UnsupportedOperationException(); }
		public void swap(String location) { throw new UnsupportedOperationException(); }
		public void swap(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
		public void visit(String marker, int num) { throw new UnsupportedOperationException(); }
		public void visit(Supplier<String> markerGetter, int num) { throw new UnsupportedOperationException(); }
		public void addZoneText(String label) { throw new UnsupportedOperationException(); }
		public void addZoneValue(long value) { throw new UnsupportedOperationException(); }
		public void setZoneColor(int color) { throw new UnsupportedOperationException(); }
		public UnionProfiler() {}
	}
}
