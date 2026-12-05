package net.minecraft.util.profiling.jfr.sample;

import jdk.jfr.consumer.RecordedEvent;
import java.time.Duration;
import java.time.Instant;

public record ServerTickTimeSample(Instant time, Duration averageTickMs) {
	public static ServerTickTimeSample fromEvent(RecordedEvent event) { throw new UnsupportedOperationException(); }
}
