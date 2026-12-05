package net.minecraft.world.chunk;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.collection.BoundedRegionArray;
import net.minecraft.util.function.Finishable;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public record ChunkGenerationStep(ChunkStatus targetStatus, GenerationDependencies directDependencies, GenerationDependencies accumulatedDependencies, int blockStateWriteRadius, GenerationTask task) {
	public int getAdditionalLevel(ChunkStatus status) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> run(ChunkGenerationContext context, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) { throw new UnsupportedOperationException(); }
	private Chunk finalizeGeneration(Chunk chunk, Finishable finishCallback) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ChunkStatus targetStatus;
		private ChunkGenerationStep previousStep;
		private ChunkStatus[] directDependencies;
		private int blockStateWriteRadius;
		private GenerationTask task;
		public Builder(ChunkStatus targetStatus) { throw new UnsupportedOperationException(); }
		public Builder(ChunkStatus targetStatus, ChunkGenerationStep previousStep) { throw new UnsupportedOperationException(); }
		public ChunkGenerationStep.Builder dependsOn(ChunkStatus status, int level) { throw new UnsupportedOperationException(); }
		public ChunkGenerationStep.Builder blockStateWriteRadius(int blockStateWriteRadius) { throw new UnsupportedOperationException(); }
		public ChunkGenerationStep.Builder task(GenerationTask task) { throw new UnsupportedOperationException(); }
		public ChunkGenerationStep build() { throw new UnsupportedOperationException(); }
		private ChunkStatus[] accumulateDependencies() { throw new UnsupportedOperationException(); }
		private int getParentStatus(ChunkStatus status) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
}
