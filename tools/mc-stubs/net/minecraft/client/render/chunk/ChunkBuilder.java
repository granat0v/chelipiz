package net.minecraft.client.render.chunk;

import com.google.common.collect.Queues;
import com.mojang.blaze3d.systems.VertexSorter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.math.*;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiler.ScopedProfiler;
import net.minecraft.util.thread.NameableExecutor;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class ChunkBuilder {
	private ChunkRenderTaskScheduler scheduler;
	private Queue<Runnable> uploadQueue;
	public Executor uploadExecutor;
	public Queue<AbstractChunkRenderData> renderQueue;
	public BlockBufferAllocatorStorage buffers;
	private BlockBufferBuilderPool buffersPool;
	public boolean stopped;
	private SimpleConsecutiveExecutor consecutiveExecutor;
	private NameableExecutor executor;
	public ClientWorld world;
	public WorldRenderer worldRenderer;
	public Vec3d cameraPosition;
	public SectionBuilder sectionBuilder;
	public ChunkBuilder(ClientWorld world, WorldRenderer worldRenderer, NameableExecutor executor, BufferBuilderStorage bufferBuilderStorage, BlockRenderManager blockRenderManager, BlockEntityRenderManager blockEntityRenderDispatcher) { throw new UnsupportedOperationException(); }
	public void setWorld(ClientWorld world) { throw new UnsupportedOperationException(); }
	private void scheduleRunTasks() { throw new UnsupportedOperationException(); }
	public void setCameraPosition(Vec3d cameraPosition) { throw new UnsupportedOperationException(); }
	public void upload() { throw new UnsupportedOperationException(); }
	public void rebuild(ChunkBuilder.BuiltChunk chunk, ChunkRendererRegionBuilder builder) { throw new UnsupportedOperationException(); }
	public void send(ChunkBuilder.BuiltChunk.Task task) { throw new UnsupportedOperationException(); }
	public void cancelAllTasks() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	public int getScheduledTaskCount() { throw new UnsupportedOperationException(); }
	public int getChunksToUpload() { throw new UnsupportedOperationException(); }
	public int getFreeBufferCount() { throw new UnsupportedOperationException(); }
	public class BuiltChunk {
		public static int CHUNK_SIZE;
		public int index;
		public AtomicReference<AbstractChunkRenderData> currentRenderData;
		private ChunkBuilder.BuiltChunk.RebuildTask rebuildTask;
		private ChunkBuilder.BuiltChunk.SortTask sortTask;
		private Box boundingBox;
		private boolean needsRebuild;
		public long sectionPos;
		public BlockPos.Mutable origin;
		private boolean needsImportantRebuild;
		private long uploadStartTimeMs;
		private long fadeInDurationMs;
		private boolean fullyUploaded;
		public BuiltChunk(int index, long sectionPos) { throw new UnsupportedOperationException(); }
		public float getFadeInProgress(long currentTimeMs) { throw new UnsupportedOperationException(); }
		public void setFadeInDuration(long l) { throw new UnsupportedOperationException(); }
		public void setFullyUploaded(boolean bl) { throw new UnsupportedOperationException(); }
		public boolean isFullyUploaded() { throw new UnsupportedOperationException(); }
		private boolean isChunkNonEmpty(long sectionPos) { throw new UnsupportedOperationException(); }
		public boolean shouldBuild() { throw new UnsupportedOperationException(); }
		public Box getBoundingBox() { throw new UnsupportedOperationException(); }
		public CompletableFuture<Void> uploadLayer(Map<BlockRenderLayer, BuiltBuffer> buffersByLayer, ChunkRenderData renderData) { throw new UnsupportedOperationException(); }
		public CompletableFuture<Void> uploadIndices(ChunkRenderData data, BufferAllocator.CloseableBuffer buffer, BlockRenderLayer layer) { throw new UnsupportedOperationException(); }
		public void setSectionPos(long sectionPos) { throw new UnsupportedOperationException(); }
		public AbstractChunkRenderData getCurrentRenderData() { throw new UnsupportedOperationException(); }
		public void clear() { throw new UnsupportedOperationException(); }
		public BlockPos getOrigin() { throw new UnsupportedOperationException(); }
		public long getSectionPos() { throw new UnsupportedOperationException(); }
		public void scheduleRebuild(boolean important) { throw new UnsupportedOperationException(); }
		public void cancelRebuild() { throw new UnsupportedOperationException(); }
		public boolean needsRebuild() { throw new UnsupportedOperationException(); }
		public boolean needsImportantRebuild() { throw new UnsupportedOperationException(); }
		public long getOffsetSectionPos(Direction direction) { throw new UnsupportedOperationException(); }
		public void scheduleSort(ChunkBuilder builder) { throw new UnsupportedOperationException(); }
		public boolean hasTranslucentLayer() { throw new UnsupportedOperationException(); }
		public boolean isCurrentlySorting() { throw new UnsupportedOperationException(); }
		protected void cancel() { throw new UnsupportedOperationException(); }
		public ChunkBuilder.BuiltChunk.Task createRebuildTask(ChunkRendererRegionBuilder builder) { throw new UnsupportedOperationException(); }
		public void scheduleRebuild(ChunkRendererRegionBuilder builder) { throw new UnsupportedOperationException(); }
		public void rebuild(ChunkRendererRegionBuilder builder) { throw new UnsupportedOperationException(); }
		void setCurrentRenderData(AbstractChunkRenderData data) { throw new UnsupportedOperationException(); }
		VertexSorter getVertexSorter(ChunkSectionPos sectionPos) { throw new UnsupportedOperationException(); }
		class RebuildTask extends ChunkBuilder.BuiltChunk.Task {
			protected ChunkRendererRegion region;
			public RebuildTask(ChunkRendererRegion region, boolean prioritized) { throw new UnsupportedOperationException(); }
			protected String getName() { throw new UnsupportedOperationException(); }
			public CompletableFuture<ChunkBuilder.Result> run(BlockBufferAllocatorStorage buffers) { throw new UnsupportedOperationException(); }
			public void cancel() { throw new UnsupportedOperationException(); }
			public RebuildTask() {}
		}
		class SortTask extends ChunkBuilder.BuiltChunk.Task {
			private ChunkRenderData renderData;
			public SortTask(ChunkRenderData data) { throw new UnsupportedOperationException(); }
			protected String getName() { throw new UnsupportedOperationException(); }
			public CompletableFuture<ChunkBuilder.Result> run(BlockBufferAllocatorStorage buffers) { throw new UnsupportedOperationException(); }
			public void cancel() { throw new UnsupportedOperationException(); }
			public SortTask() {}
		}
		public abstract class Task {
			protected AtomicBoolean cancelled;
			protected AtomicBoolean finished;
			protected boolean prioritized;
			public Task(boolean prioritized) { throw new UnsupportedOperationException(); }
			public abstract CompletableFuture<ChunkBuilder.Result> run(BlockBufferAllocatorStorage buffers);
			public abstract void cancel();
			protected abstract String getName();
			public boolean isPrioritized() { throw new UnsupportedOperationException(); }
			public BlockPos getOrigin() { throw new UnsupportedOperationException(); }
			public Task() {}
		}
		public BuiltChunk() {}
	}
	enum Result {
		SUCCESSFUL, CANCELLED;
	}
	public ChunkBuilder() {}
}
