package net.minecraft.util.profiler;

public enum SampleType {
	PATH_FINDING, EVENT_LOOPS, CONSECUTIVE_EXECUTORS, TICK_LOOP, JVM, CHUNK_RENDERING, CHUNK_RENDERING_DISPATCHING, CPU, GPU;
	SampleType() {}
	private String name;
	SampleType(String name) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
}
