package net.minecraft.server.world;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.*;
import net.minecraft.world.chunk.*;
import net.minecraft.world.chunk.light.LightSourceView;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.chunk.placement.StructurePlacementCalculator;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.storage.NbtScannable;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ServerChunkManager extends ChunkManager {
	private static Logger LOGGER;
	private ChunkLevelManager levelManager;
	private ServerWorld world;
	public Thread serverThread;
	public ServerLightingProvider lightingProvider;
	private ServerChunkManager.MainThreadExecutor mainThreadExecutor;
	public ServerChunkLoadingManager chunkLoadingManager;
	private PersistentStateManager persistentStateManager;
	private ChunkTicketManager ticketManager;
	private long lastTickTime;
	private boolean spawnMonsters;
	private static int CACHE_SIZE;
	private long[] chunkPosCache;
	private ChunkStatus[] chunkStatusCache;
	private Chunk[] chunkCache;
	private List<WorldChunk> spawningChunks;
	private Set<ChunkHolder> chunksToBroadcastUpdate;
	private SpawnHelper.Info spawnInfo;
	public ServerChunkManager(ServerWorld world, LevelStorage.Session session, DataFixer dataFixer, StructureTemplateManager structureTemplateManager, Executor workerExecutor, ChunkGenerator chunkGenerator, int viewDistance, int simulationDistance, boolean dsync, ChunkStatusChangeListener chunkStatusChangeListener, Supplier<PersistentStateManager> supplier) { throw new UnsupportedOperationException(); }
	public ServerLightingProvider getLightingProvider() { throw new UnsupportedOperationException(); }
	private ChunkHolder getChunkHolder(long pos) { throw new UnsupportedOperationException(); }
	private void putInCache(long pos, Chunk chunk, ChunkStatus status) { throw new UnsupportedOperationException(); }
	public Chunk getChunk(int x, int z, ChunkStatus leastStatus, boolean create) { throw new UnsupportedOperationException(); }
	public WorldChunk getWorldChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	private void initChunkCaches() { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<Chunk>> getChunkFutureSyncOnMainThread(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) { throw new UnsupportedOperationException(); }
	private CompletableFuture<OptionalChunk<Chunk>> getChunkFuture(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) { throw new UnsupportedOperationException(); }
	private boolean isMissingForLevel(ChunkHolder holder, int maxLevel) { throw new UnsupportedOperationException(); }
	public boolean isChunkLoaded(int x, int z) { throw new UnsupportedOperationException(); }
	public LightSourceView getChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public World getWorld() { throw new UnsupportedOperationException(); }
	public boolean executeQueuedTasks() { throw new UnsupportedOperationException(); }
	public boolean updateChunks() { throw new UnsupportedOperationException(); }
	public boolean isTickingFutureReady(long pos) { throw new UnsupportedOperationException(); }
	public void save(boolean flush) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking, boolean tickChunks) { throw new UnsupportedOperationException(); }
	private void tickChunks() { throw new UnsupportedOperationException(); }
	private void broadcastUpdates(Profiler profiler) { throw new UnsupportedOperationException(); }
	private void tickChunks(Profiler profiler, long timeDelta) { throw new UnsupportedOperationException(); }
	private void tickSpawningChunk(WorldChunk chunk, long timeDelta, List<SpawnGroup> spawnableGroups, SpawnHelper.Info info) { throw new UnsupportedOperationException(); }
	private void ifChunkLoaded(long pos, Consumer<WorldChunk> chunkConsumer) { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	public int getPendingTasks() { throw new UnsupportedOperationException(); }
	public ChunkGenerator getChunkGenerator() { throw new UnsupportedOperationException(); }
	public StructurePlacementCalculator getStructurePlacementCalculator() { throw new UnsupportedOperationException(); }
	public NoiseConfig getNoiseConfig() { throw new UnsupportedOperationException(); }
	public int getLoadedChunkCount() { throw new UnsupportedOperationException(); }
	public void markForUpdate(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onLightUpdate(LightType type, ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldResetIdleTimeout() { throw new UnsupportedOperationException(); }
	public void addTicket(ChunkTicket ticket, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> addChunkLoadingTicket(ChunkTicketType ticketType, ChunkPos pos, int radius) { throw new UnsupportedOperationException(); }
	public void addTicket(ChunkTicketType type, ChunkPos pos, int radius) { throw new UnsupportedOperationException(); }
	public void removeTicket(ChunkTicketType type, ChunkPos pos, int radius) { throw new UnsupportedOperationException(); }
	public boolean setChunkForced(ChunkPos pos, boolean forced) { throw new UnsupportedOperationException(); }
	public LongSet getForcedChunks() { throw new UnsupportedOperationException(); }
	public void updatePosition(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void unloadEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void loadEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void sendToNearbyPlayers(Entity entity, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	public void sendToOtherNearbyPlayers(Entity entity, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	public void applyViewDistance(int watchDistance) { throw new UnsupportedOperationException(); }
	public void applySimulationDistance(int simulationDistance) { throw new UnsupportedOperationException(); }
	public void setMobSpawnOptions(boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	public String getChunkLoadingDebugInfo(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public PersistentStateManager getPersistentStateManager() { throw new UnsupportedOperationException(); }
	public PointOfInterestStorage getPointOfInterestStorage() { throw new UnsupportedOperationException(); }
	public NbtScannable getChunkIoWorker() { throw new UnsupportedOperationException(); }
	public SpawnHelper.Info getSpawnInfo() { throw new UnsupportedOperationException(); }
	public void shutdown() { throw new UnsupportedOperationException(); }
	public void markForUpdate(ChunkHolder chunkHolder) { throw new UnsupportedOperationException(); }
	final class MainThreadExecutor extends ThreadExecutor<Runnable> {
		public MainThreadExecutor(World world) { throw new UnsupportedOperationException(); }
		public void runTasks(BooleanSupplier stopCondition) { throw new UnsupportedOperationException(); }
		public Runnable createTask(Runnable runnable) { throw new UnsupportedOperationException(); }
		protected boolean canExecute(Runnable task) { throw new UnsupportedOperationException(); }
		protected boolean shouldExecuteAsync() { throw new UnsupportedOperationException(); }
		protected Thread getThread() { throw new UnsupportedOperationException(); }
		protected void executeTask(Runnable task) { throw new UnsupportedOperationException(); }
		public boolean runTask() { throw new UnsupportedOperationException(); }
		public MainThreadExecutor() {}
	}
	public ServerChunkManager() {}
}
