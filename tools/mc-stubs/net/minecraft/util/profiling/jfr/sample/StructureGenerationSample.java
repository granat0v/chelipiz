package net.minecraft.util.profiling.jfr.sample;

import jdk.jfr.consumer.RecordedEvent;
import net.minecraft.util.math.ChunkPos;
import java.time.Duration;

public record StructureGenerationSample(Duration duration, ChunkPos chunkPos, String structureName, String level, boolean success) implements LongRunningSample {
	public static StructureGenerationSample fromEvent(RecordedEvent event) { throw new UnsupportedOperationException(); }
}
