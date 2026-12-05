package net.minecraft.util.profiler;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongMaps;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.minecraft.util.Util;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

public class ProfilerSystem implements ReadableProfiler {
	private static long TIMEOUT_NANOSECONDS;
	private static Logger LOGGER;
	private List<String> path;
	private LongList timeList;
	private Map<String, ProfilerSystem.LocatedInfo> locationInfos;
	private IntSupplier endTickGetter;
	private LongSupplier timeGetter;
	private long startTime;
	private int startTick;
	private BooleanSupplier timeoutDisabled;
	private Set<Pair<String, SampleType>> sampleTypes;
	private String fullPath;
	private boolean tickStarted;
	private ProfilerSystem.LocatedInfo currentInfo;
	public ProfilerSystem(LongSupplier timeGetter, IntSupplier tickGetter, BooleanSupplier timeoutDisabled) { throw new UnsupportedOperationException(); }
	public void startTick() { throw new UnsupportedOperationException(); }
	public void endTick() { throw new UnsupportedOperationException(); }
	public void push(String location) { throw new UnsupportedOperationException(); }
	public void push(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
	public void markSampleType(SampleType type) { throw new UnsupportedOperationException(); }
	public void pop() { throw new UnsupportedOperationException(); }
	public void swap(String location) { throw new UnsupportedOperationException(); }
	public void swap(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
	private ProfilerSystem.LocatedInfo getCurrentInfo() { throw new UnsupportedOperationException(); }
	public void visit(String marker, int num) { throw new UnsupportedOperationException(); }
	public void visit(Supplier<String> markerGetter, int num) { throw new UnsupportedOperationException(); }
	public ProfileResult getResult() { throw new UnsupportedOperationException(); }
	public ProfilerSystem.LocatedInfo getInfo(String name) { throw new UnsupportedOperationException(); }
	public Set<Pair<String, SampleType>> getSampleTargets() { throw new UnsupportedOperationException(); }
	public static class LocatedInfo implements ProfileLocationInfo {
		public long maxTime;
		public long minTime;
		public long totalTime;
		public long visits;
		public Object2LongOpenHashMap<String> counts;
		public long getTotalTime() { throw new UnsupportedOperationException(); }
		public long getMaxTime() { throw new UnsupportedOperationException(); }
		public long getVisitCount() { throw new UnsupportedOperationException(); }
		public Object2LongMap<String> getCounts() { throw new UnsupportedOperationException(); }
	}
	public ProfilerSystem() {}
}
