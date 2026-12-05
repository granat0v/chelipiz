package net.minecraft.world.chunk;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import java.util.Locale;

public final class GenerationDependencies {
	private ImmutableList<ChunkStatus> dependencies;
	private int[] additionalLevelsByStatus;
	public GenerationDependencies(ImmutableList<ChunkStatus> dependencies) { throw new UnsupportedOperationException(); }
	public ImmutableList<ChunkStatus> getDependencies() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public int getAdditionalLevel(ChunkStatus status) { throw new UnsupportedOperationException(); }
	public int getMaxLevel() { throw new UnsupportedOperationException(); }
	public ChunkStatus get(int index) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public GenerationDependencies() {}
}
