package net.minecraft.server.world;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.*;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtException;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkBiomeDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkRenderDistanceCenterS2CPacket;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ChunkFilter;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.network.PlayerAssociatedNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.structure.StructureStart;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.CsvWriter;
import net.minecraft.util.TriState;
import net.minecraft.util.Util;
import net.minecraft.util.collection.BoundedRegionArray;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.*;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.ChunkLoadingManager;
import net.minecraft.world.PersistentStateManager;
import net.minecraft.world.World;
import net.minecraft.world.chunk.*;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
import net.minecraft.world.gen.chunk.placement.StructurePlacementCalculator;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.storage.StorageKey;
import net.minecraft.world.storage.VersionedChunkStorage;
import net.minecraft.world.updater.FeatureUpdater;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;
import java.util.stream.Stream;

public class ServerChunkLoadingManager extends VersionedChunkStorage implements ChunkHolder.PlayersWatchingChunkProvider, ChunkLoadingManager {
	private static OptionalChunk<List<Chunk>> UNLOADED_CHUNKS;
	private static CompletableFuture<OptionalChunk<List<Chunk>>> UNLOADED_CHUNKS_FUTURE;
	private static byte PROTO_CHUNK;
	private static byte UNMARKED_CHUNK;
	private static byte LEVEL_CHUNK;
	private static Logger LOGGER;
	private static int UNLOAD_TASK_QUEUE_DRAIN_LIMIT;
	private static int MAX_CHUNKS_SAVED_PER_TICK;
	private static int CHUNK_SAVE_COOLDOWN_MS;
	private static int MAX_CONCURRENT_SAVES;
	public static int DEFAULT_VIEW_DISTANCE;
	public static int MAX_VIEW_DISTANCE;
	public static int FORCED_CHUNK_LEVEL;
	private Long2ObjectLinkedOpenHashMap<ChunkHolder> currentChunkHolders;
	private Long2ObjectLinkedOpenHashMap<ChunkHolder> chunkHolders;
	private Long2ObjectLinkedOpenHashMap<ChunkHolder> chunksToUnload;
	private List<ChunkLoader> loaders;
	public ServerWorld world;
	private ServerLightingProvider lightingProvider;
	private ThreadExecutor<Runnable> mainThreadExecutor;
	private NoiseConfig noiseConfig;
	private StructurePlacementCalculator structurePlacementCalculator;
	private ChunkTicketManager ticketManager;
	private PointOfInterestStorage pointOfInterestStorage;
	public LongSet unloadedChunks;
	private boolean chunkHolderListDirty;
	private ChunkTaskScheduler worldGenScheduler;
	private ChunkTaskScheduler lightScheduler;
	private ChunkStatusChangeListener chunkStatusChangeListener;
	private ServerChunkLoadingManager.LevelManager levelManager;
	private String saveDir;
	private PlayerChunkWatchingManager playerChunkWatchingManager;
	private Int2ObjectMap<ServerChunkLoadingManager.EntityTracker> entityTrackers;
	private Long2ByteMap chunkToType;
	private Long2LongMap chunkToNextSaveTimeMs;
	private LongSet chunksToSave;
	private Queue<Runnable> unloadTaskQueue;
	private AtomicInteger chunksBeingSavedCount;
	private int watchDistance;
	private ChunkGenerationContext generationContext;
	public ServerChunkLoadingManager(ServerWorld world, LevelStorage.Session session, DataFixer dataFixer, StructureTemplateManager structureTemplateManager, Executor executor, ThreadExecutor<Runnable> mainThreadExecutor, ChunkProvider chunkProvider, ChunkGenerator chunkGenerator, ChunkStatusChangeListener chunkStatusChangeListener, Supplier<PersistentStateManager> persistentStateManagerFactory, ChunkTicketManager ticketManager, int viewDistance, boolean dsync) { throw new UnsupportedOperationException(); }
	private void markChunkNeedsSaving(ChunkPos pos) { throw new UnsupportedOperationException(); }
	protected ChunkGenerator getChunkGenerator() { throw new UnsupportedOperationException(); }
	protected StructurePlacementCalculator getStructurePlacementCalculator() { throw new UnsupportedOperationException(); }
	protected NoiseConfig getNoiseConfig() { throw new UnsupportedOperationException(); }
	public boolean isTracked(ServerPlayerEntity player, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	private boolean isOnTrackEdge(ServerPlayerEntity player, int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	protected ServerLightingProvider getLightingProvider() { throw new UnsupportedOperationException(); }
	public ChunkHolder getCurrentChunkHolder(long pos) { throw new UnsupportedOperationException(); }
	protected ChunkHolder getChunkHolder(long pos) { throw new UnsupportedOperationException(); }
	public ChunkStatus getStatus(long chunkPos) { throw new UnsupportedOperationException(); }
	protected IntSupplier getCompletedLevelSupplier(long pos) { throw new UnsupportedOperationException(); }
	public String getChunkLoadingDebugInfo(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	CompletableFuture<OptionalChunk<List<Chunk>>> getRegion(ChunkHolder centerChunk, int margin, IntFunction<ChunkStatus> distanceToStatus) { throw new UnsupportedOperationException(); }
	public CrashException crash(IllegalStateException exception, String details) { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<WorldChunk>> makeChunkEntitiesTickable(ChunkHolder holder) { throw new UnsupportedOperationException(); }
	ChunkHolder setLevel(long pos, int level, ChunkHolder holder, int i) { throw new UnsupportedOperationException(); }
	private void updateLevel(ChunkPos pos, IntSupplier levelGetter, int targetLevel, IntConsumer levelSetter) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	protected void save(boolean flush) { throw new UnsupportedOperationException(); }
	protected void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	public boolean shouldDelayShutdown() { throw new UnsupportedOperationException(); }
	private void unloadChunks(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	private void saveChunks(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	private void tryUnloadChunk(long pos, ChunkHolder chunk) { throw new UnsupportedOperationException(); }
	protected boolean updateHolderMap() { throw new UnsupportedOperationException(); }
	private CompletableFuture<Chunk> loadChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	private Chunk recoverFromException(Throwable throwable, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private Chunk getProtoChunk(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private void markAsProtoChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	private byte mark(ChunkPos pos, ChunkType type) { throw new UnsupportedOperationException(); }
	public AbstractChunkHolder acquire(long pos) { throw new UnsupportedOperationException(); }
	public void release(AbstractChunkHolder chunkHolder) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> generate(AbstractChunkHolder chunkHolder, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks) { throw new UnsupportedOperationException(); }
	public ChunkLoader createLoader(ChunkStatus requestedStatus, ChunkPos pos) { throw new UnsupportedOperationException(); }
	private void schedule(ChunkLoader loader) { throw new UnsupportedOperationException(); }
	public void updateChunks() { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<WorldChunk>> makeChunkTickable(ChunkHolder holder) { throw new UnsupportedOperationException(); }
	private void sendToPlayers(ChunkHolder chunkHolder, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public CompletableFuture<OptionalChunk<WorldChunk>> makeChunkAccessible(ChunkHolder holder) { throw new UnsupportedOperationException(); }
	public Stream<ChunkHolder> getChunkHolders(ChunkStatus status) { throw new UnsupportedOperationException(); }
	private boolean save(ChunkHolder chunkHolder, long currentTime) { throw new UnsupportedOperationException(); }
	private boolean save(Chunk chunk) { throw new UnsupportedOperationException(); }
	private boolean isLevelChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	protected void setViewDistance(int watchDistance) { throw new UnsupportedOperationException(); }
	int getViewDistance(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void track(ServerPlayerEntity player, ChunkPos pos) { throw new UnsupportedOperationException(); }
	private static void track(ServerPlayerEntity player, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private static void untrack(ServerPlayerEntity player, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public WorldChunk getPostProcessedChunk(long pos) { throw new UnsupportedOperationException(); }
	public int getLoadedChunkCount() { throw new UnsupportedOperationException(); }
	public ChunkLevelManager getLevelManager() { throw new UnsupportedOperationException(); }
	void dump(Writer writer) throws IOException { throw new UnsupportedOperationException(); }
	private static String getFutureStatus(CompletableFuture<OptionalChunk<WorldChunk>> future) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Optional<NbtCompound>> getUpdatedChunkNbt(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private NbtCompound updateChunkNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static NbtCompound getContextNbt(RegistryKey<World> dimensionKey, Optional<RegistryKey<MapCodec<? extends ChunkGenerator>>> chunkGeneratorKey) { throw new UnsupportedOperationException(); }
	void collectSpawningChunks(List<WorldChunk> chunks) { throw new UnsupportedOperationException(); }
	void forEachBlockTickingChunk(Consumer<WorldChunk> chunkConsumer) { throw new UnsupportedOperationException(); }
	boolean shouldTick(ChunkPos pos) { throw new UnsupportedOperationException(); }
	boolean isAnyNonSpectatorWithin(BlockPos pos, int distance) { throw new UnsupportedOperationException(); }
	private boolean isAnyPlayerTicking(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayersWatchingChunk(ChunkPos pos) { throw new UnsupportedOperationException(); }
	private boolean canTickChunk(ServerPlayerEntity player, ChunkPos pos) { throw new UnsupportedOperationException(); }
	private boolean isNonSpectatorWithinDistance(ServerPlayerEntity player, Vec3d pos, int distance) { throw new UnsupportedOperationException(); }
	private static double getSquaredDistance(ChunkPos chunkPos, Vec3d pos) { throw new UnsupportedOperationException(); }
	private boolean doesNotGenerateChunks(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	void handlePlayerAddedOrRemoved(ServerPlayerEntity player, boolean added) { throw new UnsupportedOperationException(); }
	private void updateWatchedSection(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void updatePosition(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void sendWatchPackets(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void sendWatchPackets(ServerPlayerEntity player, ChunkFilter chunkFilter) { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayersWatchingChunk(ChunkPos chunkPos, boolean onlyOnWatchDistanceEdge) { throw new UnsupportedOperationException(); }
	protected void loadEntity(Entity entity) { throw new UnsupportedOperationException(); }
	protected void unloadEntity(Entity entity) { throw new UnsupportedOperationException(); }
	protected void tickEntityMovement() { throw new UnsupportedOperationException(); }
	public void sendToOtherNearbyPlayers(Entity entity, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	public void sendToOtherNearbyPlayersIf(Entity entity, Packet<? super ClientPlayPacketListener> packet, Predicate<ServerPlayerEntity> predicate) { throw new UnsupportedOperationException(); }
	protected void sendToNearbyPlayers(Entity entity, Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
	public boolean hasTrackingPlayer(Entity entity) { throw new UnsupportedOperationException(); }
	public void forEachEntityTrackedBy(ServerPlayerEntity player, Consumer<Entity> action) { throw new UnsupportedOperationException(); }
	public void sendChunkBiomePackets(List<Chunk> chunks) { throw new UnsupportedOperationException(); }
	protected PointOfInterestStorage getPointOfInterestStorage() { throw new UnsupportedOperationException(); }
	public String getSaveDir() { throw new UnsupportedOperationException(); }
	void onChunkStatusChange(ChunkPos chunkPos, ChunkLevelType levelType) { throw new UnsupportedOperationException(); }
	public void forceLighting(ChunkPos centerPos, int radius) { throw new UnsupportedOperationException(); }
	public void forEachChunk(Consumer<WorldChunk> action) { throw new UnsupportedOperationException(); }
	class EntityTracker implements EntityTrackerEntry.TrackerPacketSender {
		public EntityTrackerEntry entry;
		public Entity entity;
		private int maxDistance;
		public ChunkSectionPos trackedSection;
		public Set<PlayerAssociatedNetworkHandler> listeners;
		public EntityTracker(Entity entity, int maxDistance, int tickInterval, boolean alwaysUpdateVelocity) { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public void sendToListeners(Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
		public void sendToSelfAndListeners(Packet<? super ClientPlayPacketListener> packet) { throw new UnsupportedOperationException(); }
		public void sendToListenersIf(Packet<? super ClientPlayPacketListener> packet, Predicate<ServerPlayerEntity> predicate) { throw new UnsupportedOperationException(); }
		public void stopTracking() { throw new UnsupportedOperationException(); }
		public void stopTracking(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
		public void updateTrackedStatus(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
		private int adjustTrackingDistance(int initialDistance) { throw new UnsupportedOperationException(); }
		private int getMaxTrackDistance() { throw new UnsupportedOperationException(); }
		public void updateTrackedStatus(List<ServerPlayerEntity> players) { throw new UnsupportedOperationException(); }
		public EntityTracker() {}
	}
	class LevelManager extends ChunkLevelManager {
		public LevelManager(ChunkTicketManager ticketManager, Executor executor, Executor mainThreadExecutor) { throw new UnsupportedOperationException(); }
		protected boolean isUnloaded(long pos) { throw new UnsupportedOperationException(); }
		protected ChunkHolder getChunkHolder(long pos) { throw new UnsupportedOperationException(); }
		protected ChunkHolder setLevel(long pos, int level, ChunkHolder holder, int i) { throw new UnsupportedOperationException(); }
		public LevelManager() {}
	}
	public ServerChunkLoadingManager() {}
}
