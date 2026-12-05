package net.minecraft.util.profiler;

public class DummyRecorder implements Recorder {
	public static Recorder INSTANCE;
	public void stop() { throw new UnsupportedOperationException(); }
	public void forceStop() { throw new UnsupportedOperationException(); }
	public void startTick() { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public Profiler getProfiler() { throw new UnsupportedOperationException(); }
	public void endTick() { throw new UnsupportedOperationException(); }
}
