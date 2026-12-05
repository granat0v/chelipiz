package net.minecraft.util.profiling.jfr.sample;

import net.minecraft.util.math.Quantiles;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public record LongRunningSampleStatistics<T>(T fastestSample, T slowestSample, T secondSlowestSample, int count, Map<Integer, Double> quantiles, Duration totalDuration) {
	public static <T extends LongRunningSample>Optional<LongRunningSampleStatistics<T>> fromSamples(List<T> samples) { throw new UnsupportedOperationException(); }
}
