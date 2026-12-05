package net.minecraft.util.profiling.jfr.sample;

import com.google.common.base.MoreObjects;
import jdk.jfr.consumer.RecordedEvent;
import jdk.jfr.consumer.RecordedThread;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public record ThreadAllocationStatisticsSample(Instant time, String threadName, long allocated) {
	private static String UNKNOWN;
	public static ThreadAllocationStatisticsSample fromEvent(RecordedEvent event) { throw new UnsupportedOperationException(); }
	public static ThreadAllocationStatisticsSample.AllocationMap toAllocationMap(List<ThreadAllocationStatisticsSample> samples) { throw new UnsupportedOperationException(); }
	public record AllocationMap(Map<String, Double> allocations) {
	}
}
