package net.minecraft.world.chunk;

import net.minecraft.server.world.OptionalChunk;
import net.minecraft.util.collection.BoundedRegionArray;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiler.ScopedProfiler;
import net.minecraft.world.ChunkLoadingManager;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ChunkLoader {
	private ChunkLoadingManager chunkLoadingManager;
	private ChunkPos pos;
	private ChunkStatus currentlyLoadingStatus;
	public ChunkStatus targetStatus;
	private boolean pendingDisposal;
	private List<CompletableFuture<OptionalChunk<Chunk>>> futures;
	private BoundedRegionArray<AbstractChunkHolder> chunks;
	private boolean allowGeneration;
	public ChunkLoader(ChunkLoadingManager chunkLoadingManager, ChunkStatus targetStatus, ChunkPos pos, BoundedRegionArray<AbstractChunkHolder> chunks) { throw new UnsupportedOperationException(); }
	public static ChunkLoader create(ChunkLoadingManager chunkLoadingManager, ChunkStatus targetStatus, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run() { throw new UnsupportedOperationException(); }
	private void loadNextStatus() { throw new UnsupportedOperationException(); }
	public void markPendingDisposal() { throw new UnsupportedOperationException(); }
	private void dispose() { throw new UnsupportedOperationException(); }
	private boolean isGenerationUnnecessary() { throw new UnsupportedOperationException(); }
	public AbstractChunkHolder getHolder() { throw new UnsupportedOperationException(); }
	private void loadAll(ChunkStatus targetStatus, boolean allowGeneration) { throw new UnsupportedOperationException(); }
	private int getAdditionalLevel(ChunkStatus status, boolean generate) { throw new UnsupportedOperationException(); }
	private boolean load(ChunkStatus targetStatus, boolean allowGeneration, AbstractChunkHolder chunkHolder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<?> getLatestPendingFuture() { throw new UnsupportedOperationException(); }
	public ChunkLoader() {}
}
