package net.minecraft.util.profiler;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public class EmptyProfileResult implements ProfileResult {
	public static EmptyProfileResult INSTANCE;
	public EmptyProfileResult() { throw new UnsupportedOperationException(); }
	public List<ProfilerTiming> getTimings(String parentPath) { throw new UnsupportedOperationException(); }
	public boolean save(Path path) { throw new UnsupportedOperationException(); }
	public long getStartTime() { throw new UnsupportedOperationException(); }
	public int getStartTick() { throw new UnsupportedOperationException(); }
	public long getEndTime() { throw new UnsupportedOperationException(); }
	public int getEndTick() { throw new UnsupportedOperationException(); }
	public String getRootTimings() { throw new UnsupportedOperationException(); }
}
