package net.minecraft.util.profiling.jfr.sample;

import jdk.jfr.consumer.RecordedEvent;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ColumnPos;
import net.minecraft.world.chunk.ChunkStatus;
import java.time.Duration;

public record ChunkGenerationSample(Duration duration, ChunkPos chunkPos, ColumnPos centerPos, ChunkStatus chunkStatus, String worldKey) implements LongRunningSample {
	public static ChunkGenerationSample fromEvent(RecordedEvent event) { throw new UnsupportedOperationException(); }
}
