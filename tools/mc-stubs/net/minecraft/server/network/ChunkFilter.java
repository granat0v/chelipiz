package net.minecraft.server.network;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.math.ChunkPos;
import java.util.function.Consumer;

public interface ChunkFilter {
	public static final ChunkFilter IGNORE_ALL = null;
	static ChunkFilter cylindrical(ChunkPos center, int viewDistance) { throw new UnsupportedOperationException(); }
	static void forEachChangedChunk(ChunkFilter oldFilter, ChunkFilter newFilter, Consumer<ChunkPos> newlyIncluded, Consumer<ChunkPos> justRemoved) { throw new UnsupportedOperationException(); }
	default boolean isWithinDistance(ChunkPos pos) { throw new UnsupportedOperationException(); }
	default boolean isWithinDistance(int x, int z) { throw new UnsupportedOperationException(); }
	boolean isWithinDistance(int x, int z, boolean includeEdge);
	void forEach(Consumer<ChunkPos> consumer);
	default boolean isWithinDistanceExcludingEdge(int x, int z) { throw new UnsupportedOperationException(); }
	static boolean isWithinDistanceExcludingEdge(int centerX, int centerZ, int viewDistance, int x, int z) { throw new UnsupportedOperationException(); }
	static boolean isWithinDistance(int centerX, int centerZ, int viewDistance, int x, int z, boolean includeEdge) { throw new UnsupportedOperationException(); }
	public record Cylindrical(ChunkPos center, int viewDistance) implements ChunkFilter {
		int getLeft() { throw new UnsupportedOperationException(); }
		int getBottom() { throw new UnsupportedOperationException(); }
		int getRight() { throw new UnsupportedOperationException(); }
		int getTop() { throw new UnsupportedOperationException(); }
		protected boolean overlaps(ChunkFilter.Cylindrical o) { throw new UnsupportedOperationException(); }
		public boolean isWithinDistance(int x, int z, boolean includeEdge) { throw new UnsupportedOperationException(); }
		public void forEach(Consumer<ChunkPos> consumer) { throw new UnsupportedOperationException(); }
	}
}
