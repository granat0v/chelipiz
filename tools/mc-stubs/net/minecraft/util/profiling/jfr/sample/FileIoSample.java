package net.minecraft.util.profiling.jfr.sample;

import com.mojang.datafixers.util.Pair;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.util.List;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public record FileIoSample(Duration duration, String path, long bytes) {
	public static FileIoSample.Statistics toStatistics(Duration duration, List<FileIoSample> samples) { throw new UnsupportedOperationException(); }
	public record Statistics(long totalBytes, double bytesPerSecond, long count, double countPerSecond, Duration totalDuration, List<Pair<String, Long>> topContributors) {
	}
}
