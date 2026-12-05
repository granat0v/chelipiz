package net.minecraft.util.profiling.jfr.sample;

import jdk.jfr.consumer.RecordedEvent;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record GcHeapSummarySample(Instant time, long heapUsed, GcHeapSummarySample.SummaryType summaryType) {
	public static GcHeapSummarySample fromEvent(RecordedEvent event) { throw new UnsupportedOperationException(); }
	public static GcHeapSummarySample.Statistics toStatistics(Duration duration, List<GcHeapSummarySample> samples, Duration gcDuration, int count) { throw new UnsupportedOperationException(); }
	private static double getAllocatedBytesPerSecond(List<GcHeapSummarySample> samples) { throw new UnsupportedOperationException(); }
	public record Statistics(Duration duration, Duration gcDuration, int count, double allocatedBytesPerSecond) {
		public float getGcDurationRatio() { throw new UnsupportedOperationException(); }
	}
	enum SummaryType {
		BEFORE_GC, AFTER_GC;
	}
}
