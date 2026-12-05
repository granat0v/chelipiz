package net.minecraft.util.profiler;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongMaps;
import net.minecraft.SharedConstants;
import net.minecraft.util.crash.ReportType;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public class ProfileResultImpl implements ProfileResult {
	private static Logger LOGGER;
	private static ProfileLocationInfo EMPTY_INFO;
	private static Splitter PATH_SPLITTER;
	private static Comparator<Entry<String, ProfileResultImpl.CounterInfo>> COUNTER_COMPARATOR;
	private Map<String, ? extends ProfileLocationInfo> locationInfos;
	private long startTime;
	private int startTick;
	private long endTime;
	private int endTick;
	private int tickDuration;
	public ProfileResultImpl(Map<String, ? extends ProfileLocationInfo> locationInfos, long startTime, int startTick, long endTime, int endTick) { throw new UnsupportedOperationException(); }
	private ProfileLocationInfo getInfo(String path) { throw new UnsupportedOperationException(); }
	public List<ProfilerTiming> getTimings(String parentPath) { throw new UnsupportedOperationException(); }
	private static boolean isSubpath(String parent, String path) { throw new UnsupportedOperationException(); }
	private Map<String, ProfileResultImpl.CounterInfo> setupCounters() { throw new UnsupportedOperationException(); }
	public long getStartTime() { throw new UnsupportedOperationException(); }
	public int getStartTick() { throw new UnsupportedOperationException(); }
	public long getEndTime() { throw new UnsupportedOperationException(); }
	public int getEndTick() { throw new UnsupportedOperationException(); }
	public boolean save(Path path) { throw new UnsupportedOperationException(); }
	protected String asString(long timeSpan, int tickSpan) { throw new UnsupportedOperationException(); }
	public String getRootTimings() { throw new UnsupportedOperationException(); }
	private static StringBuilder indent(StringBuilder sb, int size) { throw new UnsupportedOperationException(); }
	private void appendTiming(int level, String name, StringBuilder sb) { throw new UnsupportedOperationException(); }
	private void appendCounter(int depth, String name, ProfileResultImpl.CounterInfo info, int tickSpan, StringBuilder sb) { throw new UnsupportedOperationException(); }
	private void appendCounterDump(Map<String, ProfileResultImpl.CounterInfo> counters, StringBuilder sb, int tickSpan) { throw new UnsupportedOperationException(); }
	public int getTickSpan() { throw new UnsupportedOperationException(); }
	static class CounterInfo {
		public long selfTime;
		public long totalTime;
		public Map<String, ProfileResultImpl.CounterInfo> subCounters;
		public void add(Iterator<String> pathIterator, long time) { throw new UnsupportedOperationException(); }
	}
	public ProfileResultImpl() {}
}
