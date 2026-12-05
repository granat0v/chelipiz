package net.minecraft.server.world;

import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraft.SharedConstants;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkProvider;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntSupplier;

public class ServerLightingProvider extends LightingProvider implements AutoCloseable {
	public static int MAX_QUEUED_TASKS;
	private static Logger LOGGER;
	private SimpleConsecutiveExecutor processor;
	private ObjectList<Pair<ServerLightingProvider.Stage, Runnable>> pendingTasks;
	private ServerChunkLoadingManager chunkLoadingManager;
	private ChunkTaskScheduler executor;
	private int taskBatchSize;
	private AtomicBoolean ticking;
	public ServerLightingProvider(ChunkProvider chunkProvider, ServerChunkLoadingManager chunkLoadingManager, boolean hasBlockLight, SimpleConsecutiveExecutor processor, ChunkTaskScheduler executor) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public int doLightUpdates() { throw new UnsupportedOperationException(); }
	public void checkBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void updateChunkStatus(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public void setSectionStatus(ChunkSectionPos pos, boolean notReady) { throw new UnsupportedOperationException(); }
	public void propagateLight(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void setColumnEnabled(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
	public void enqueueSectionData(LightType lightType, ChunkSectionPos pos, ChunkNibbleArray nibbles) { throw new UnsupportedOperationException(); }
	private void enqueue(int x, int z, ServerLightingProvider.Stage stage, Runnable task) { throw new UnsupportedOperationException(); }
	private void enqueue(int x, int z, IntSupplier completedLevelSupplier, ServerLightingProvider.Stage stage, Runnable task) { throw new UnsupportedOperationException(); }
	public void setRetainData(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> initializeLight(Chunk chunk, boolean bl) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> light(Chunk chunk, boolean excludeBlocks) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void runTasks() { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> enqueue(int x, int z) { throw new UnsupportedOperationException(); }
	static enum Stage {
		PRE_UPDATE, POST_UPDATE;
	}
	public ServerLightingProvider() {}
}
