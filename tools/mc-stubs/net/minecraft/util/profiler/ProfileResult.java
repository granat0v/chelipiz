package net.minecraft.util.profiler;

import java.nio.file.Path;
import java.util.List;

public interface ProfileResult {
	public static final char SPLITTER_CHAR = '\0';
	List<ProfilerTiming> getTimings(String parentPath);
	boolean save(Path path);
	long getStartTime();
	int getStartTick();
	long getEndTime();
	int getEndTick();
	default long getTimeSpan() { throw new UnsupportedOperationException(); }
	default int getTickSpan() { throw new UnsupportedOperationException(); }
	String getRootTimings();
	static String getHumanReadableName(String path) { throw new UnsupportedOperationException(); }
}
