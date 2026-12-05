package net.minecraft.world.chunk;

import com.mojang.datafixers.util.Pair;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ChunkLevelType;
import net.minecraft.server.world.ChunkLevels;
import net.minecraft.server.world.OptionalChunk;
import net.minecraft.server.world.ServerChunkLoadingManager;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.collection.BoundedRegionArray;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.ChunkLoadingManager;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public abstract class AbstractChunkHolder {
	private static List<ChunkStatus> STATUSES;
	private static OptionalChunk<Chunk> NOT_DONE;
	public static OptionalChunk<Chunk> UNLOADED;
	public static CompletableFuture<OptionalChunk<Chunk>> UNLOADED_FUTURE;
	protected ChunkPos pos;
	private ChunkStatus status;
	private AtomicReference< ChunkStatus> currentStatus;
	private AtomicReferenceArray< CompletableFuture<OptionalChunk<Chunk>>> chunkFuturesByStatus;
	private AtomicReference< ChunkLoader> chunkLoader;
	private AtomicInteger refCount;
	private CompletableFuture<Void> referenceFuture;
	public AbstractChunkHolder(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<Chunk>> load(ChunkStatus requestedStatus, ServerChunkLoadingManager chunkLoadingManager) { throw new UnsupportedOperationException(); }
	CompletableFuture<OptionalChunk<Chunk>> generate(ChunkGenerationStep step, ChunkLoadingManager chunkLoadingManager, BoundedRegionArray<AbstractChunkHolder> chunks) { throw new UnsupportedOperationException(); }
	public void updateStatus(ServerChunkLoadingManager chunkLoadingManager) { throw new UnsupportedOperationException(); }
	public void replaceWith(WrapperProtoChunk chunk) { throw new UnsupportedOperationException(); }
	void clearLoader(ChunkLoader loader) { throw new UnsupportedOperationException(); }
	private void createLoader(ServerChunkLoadingManager chunkLoadingManager, ChunkStatus requestedStatus) { throw new UnsupportedOperationException(); }
	private CompletableFuture<OptionalChunk<Chunk>> getOrCreateFuture(ChunkStatus status) { throw new UnsupportedOperationException(); }
	private void unload(ChunkStatus from, ChunkStatus to) { throw new UnsupportedOperationException(); }
	private void unload(int statusIndex, CompletableFuture<OptionalChunk<Chunk>> previousFuture) { throw new UnsupportedOperationException(); }
	private void completeChunkFuture(ChunkStatus status, Chunk chunk) { throw new UnsupportedOperationException(); }
	private ChunkStatus getMaxPendingStatus(ChunkStatus upperBound) { throw new UnsupportedOperationException(); }
	private boolean progressStatus(ChunkStatus nextStatus) { throw new UnsupportedOperationException(); }
	private boolean cannotBeLoaded(ChunkStatus status) { throw new UnsupportedOperationException(); }
	protected abstract void combineSavingFuture(CompletableFuture<?> savingFuture);
	public void incrementRefCount() { throw new UnsupportedOperationException(); }
	public void decrementRefCount() { throw new UnsupportedOperationException(); }
	public Chunk getUncheckedOrNull(ChunkStatus requestedStatus) { throw new UnsupportedOperationException(); }
	public Chunk getOrNull(ChunkStatus requestedStatus) { throw new UnsupportedOperationException(); }
	public Chunk getLatest() { throw new UnsupportedOperationException(); }
	public ChunkStatus getActualStatus() { throw new UnsupportedOperationException(); }
	public ChunkPos getPos() { throw new UnsupportedOperationException(); }
	public ChunkLevelType getLevelType() { throw new UnsupportedOperationException(); }
	public abstract int getLevel();
	public abstract int getCompletedLevel();
	public List<Pair<ChunkStatus, CompletableFuture<OptionalChunk<Chunk>>>> enumerateFutures() { throw new UnsupportedOperationException(); }
	public ChunkStatus getLatestStatus() { throw new UnsupportedOperationException(); }
	public AbstractChunkHolder() {}
}
