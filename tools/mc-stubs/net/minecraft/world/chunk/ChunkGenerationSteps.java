package net.minecraft.world.chunk;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

public record ChunkGenerationSteps(ImmutableList<ChunkGenerationStep> steps) {
	public static ChunkGenerationSteps GENERATION;
	public static ChunkGenerationSteps LOADING;
	public ChunkGenerationStep get(ChunkStatus status) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private List<ChunkGenerationStep> steps;
		public ChunkGenerationSteps build() { throw new UnsupportedOperationException(); }
		public ChunkGenerationSteps.Builder then(ChunkStatus status, UnaryOperator<ChunkGenerationStep.Builder> stepFactory) { throw new UnsupportedOperationException(); }
	}
}
