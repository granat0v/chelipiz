package net.minecraft.server.world;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.*;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SnowBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeTypeCache;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonFight;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SkeletonHorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.map.MapState;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.particle.BlockParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.scoreboard.ServerScoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.debug.SubscriptionTracker;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerWaypointHandler;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.crash.ReportType;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.function.LazyIterationConsumer;
import net.minecraft.util.math.*;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSequencesState;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.village.raid.Raid;
import net.minecraft.village.raid.RaidManager;
import net.minecraft.world.*;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.block.OrientationHelper;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.*;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import net.minecraft.world.dimension.PortalForcer;
import net.minecraft.world.entity.EntityHandler;
import net.minecraft.world.entity.EntityLookup;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.listener.EntityGameEventHandler;
import net.minecraft.world.event.listener.GameEventDispatchManager;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.explosion.ExplosionBehavior;
import net.minecraft.world.explosion.ExplosionImpl;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.level.ServerWorldProperties;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.poi.PointOfInterest;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraft.world.poi.PointOfInterestTypes;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.spawner.SpecialSpawner;
import net.minecraft.world.storage.ChunkDataAccess;
import net.minecraft.world.storage.EntityChunkDataAccess;
import net.minecraft.world.storage.StorageKey;
import net.minecraft.world.storage.VersionedChunkStorage;
import net.minecraft.world.tick.TickManager;
import net.minecraft.world.tick.WorldTickScheduler;
import net.minecraft.world.waypoint.ServerWaypoint;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ServerWorld extends World implements EntityLookupView, StructureWorldAccess {
	public static BlockPos END_SPAWN_POS;
	public static IntProvider CLEAR_WEATHER_DURATION_PROVIDER;
	public static IntProvider RAIN_WEATHER_DURATION_PROVIDER;
	private static IntProvider CLEAR_THUNDER_WEATHER_DURATION_PROVIDER;
	public static IntProvider THUNDER_WEATHER_DURATION_PROVIDER;
	private static Logger LOGGER;
	private static int SERVER_IDLE_COOLDOWN;
	private static int MAX_TICKS;
	public List<ServerPlayerEntity> players;
	private ServerChunkManager chunkManager;
	private MinecraftServer server;
	private ServerWorldProperties worldProperties;
	public EntityList entityList;
	private ServerWaypointHandler waypointHandler;
	private WorldEnvironmentAttributeAccess environmentAttributeAccess;
	private ServerEntityManager<Entity> entityManager;
	private GameEventDispatchManager gameEventDispatchManager;
	public boolean savingDisabled;
	private SleepManager sleepManager;
	private int idleTimeout;
	private PortalForcer portalForcer;
	private WorldTickScheduler<Block> blockTickScheduler;
	private WorldTickScheduler<Fluid> fluidTickScheduler;
	private PathNodeTypeCache pathNodeTypeCache;
	public Set<MobEntity> loadedMobs;
	public boolean duringListenerUpdate;
	protected RaidManager raidManager;
	private ObjectLinkedOpenHashSet<BlockEvent> syncedBlockEventQueue;
	private List<BlockEvent> blockEventQueue;
	private boolean inBlockTick;
	private List<SpecialSpawner> spawners;
	private EnderDragonFight enderDragonFight;
	public Int2ObjectMap<EnderDragonPart> enderDragonParts;
	private StructureAccessor structureAccessor;
	private StructureLocator structureLocator;
	private boolean shouldTickTime;
	private RandomSequencesState randomSequences;
	public SubscriptionTracker subscriptionTracker;
	public ServerWorld(MinecraftServer server, Executor workerExecutor, LevelStorage.Session session, ServerWorldProperties properties, RegistryKey<World> worldKey, DimensionOptions dimensionOptions, boolean debugWorld, long seed, List<SpecialSpawner> spawners, boolean shouldTickTime, RandomSequencesState randomSequenceState) { throw new UnsupportedOperationException(); }
	public void setEnderDragonFight(EnderDragonFight enderDragonFight) { throw new UnsupportedOperationException(); }
	public void setWeather(int clearDuration, int rainDuration, boolean raining, boolean thundering) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getGeneratorStoredBiome(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public StructureAccessor getStructureAccessor() { throw new UnsupportedOperationException(); }
	public WorldEnvironmentAttributeAccess getEnvironmentAttributes() { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	public boolean shouldTickBlocksInChunk(long chunkPos) { throw new UnsupportedOperationException(); }
	protected void tickTime() { throw new UnsupportedOperationException(); }
	public void setTimeOfDay(long timeOfDay) { throw new UnsupportedOperationException(); }
	public long getDay() { throw new UnsupportedOperationException(); }
	public void tickSpawners(boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	private void wakeSleepingPlayers() { throw new UnsupportedOperationException(); }
	public void tickChunk(WorldChunk chunk, int randomTickSpeed) { throw new UnsupportedOperationException(); }
	public void tickThunder(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public void tickIceAndSnow(BlockPos pos) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> getLightningRodPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockPos getLightningPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isInBlockTick() { throw new UnsupportedOperationException(); }
	public boolean isSleepingEnabled() { throw new UnsupportedOperationException(); }
	private void sendSleepingStatus() { throw new UnsupportedOperationException(); }
	public void updateSleepingPlayers() { throw new UnsupportedOperationException(); }
	public ServerScoreboard getScoreboard() { throw new UnsupportedOperationException(); }
	public ServerWaypointHandler getWaypointHandler() { throw new UnsupportedOperationException(); }
	public LocalDifficulty getLocalDifficulty(BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getMoonSize(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void tickWeather() { throw new UnsupportedOperationException(); }
	public void resetWeather() { throw new UnsupportedOperationException(); }
	public void resetIdleTimeout() { throw new UnsupportedOperationException(); }
	private void tickFluid(BlockPos pos, Fluid fluid) { throw new UnsupportedOperationException(); }
	private void tickBlock(BlockPos pos, Block block) { throw new UnsupportedOperationException(); }
	public void tickEntity(Entity entity) { throw new UnsupportedOperationException(); }
	private void tickPassenger(Entity vehicle, Entity passenger) { throw new UnsupportedOperationException(); }
	public void onStateReplacedWithCommands(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public boolean canEntityModifyAt(Entity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void save(ProgressListener progressListener, boolean flush, boolean savingDisabled) { throw new UnsupportedOperationException(); }
	private void savePersistentState(boolean flush) { throw new UnsupportedOperationException(); }
	public <T extends Entity>List<? extends T> getEntitiesByType(TypeFilter<Entity, T> filter, Predicate<? super T> predicate) { throw new UnsupportedOperationException(); }
	public <T extends Entity>void collectEntitiesByType(TypeFilter<Entity, T> filter, Predicate<? super T> predicate, List<? super T> result) { throw new UnsupportedOperationException(); }
	public <T extends Entity>void collectEntitiesByType(TypeFilter<Entity, T> filter, Predicate<? super T> predicate, List<? super T> result, int limit) { throw new UnsupportedOperationException(); }
	public List<? extends EnderDragonEntity> getAliveEnderDragons() { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayers(Predicate<? super ServerPlayerEntity> predicate) { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayers(Predicate<? super ServerPlayerEntity> predicate, int limit) { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getRandomAlivePlayer() { throw new UnsupportedOperationException(); }
	public boolean spawnEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean tryLoadEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void onDimensionChanged(Entity entity) { throw new UnsupportedOperationException(); }
	public void onPlayerConnected(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onPlayerRespawned(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void addPlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean addEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean spawnNewEntityAndPassengers(Entity entity) { throw new UnsupportedOperationException(); }
	public void unloadEntities(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public void removePlayer(ServerPlayerEntity player, Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void setBlockBreakingInfo(int entityId, BlockPos pos, int progress) { throw new UnsupportedOperationException(); }
	public void playSound(Entity source, double x, double y, double z, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) { throw new UnsupportedOperationException(); }
	public void playSoundFromEntity(Entity source, Entity entity, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) { throw new UnsupportedOperationException(); }
	public void syncGlobalEvent(int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	public void syncWorldEvent(Entity source, int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	public int getLogicalHeight() { throw new UnsupportedOperationException(); }
	public void emitGameEvent(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
	public void updateListeners(BlockPos pos, BlockState oldState, BlockState newState, int flags) { throw new UnsupportedOperationException(); }
	public void updateNeighbors(BlockPos pos, Block block) { throw new UnsupportedOperationException(); }
	public void updateNeighborsAlways(BlockPos pos, Block sourceBlock, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighborsExcept(BlockPos pos, Block sourceBlock, Direction direction, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockPos pos, Block sourceBlock, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, WireOrientation orientation, boolean notify) { throw new UnsupportedOperationException(); }
	public void sendEntityStatus(Entity entity, byte status) { throw new UnsupportedOperationException(); }
	public void sendEntityDamage(Entity entity, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public ServerChunkManager getChunkManager() { throw new UnsupportedOperationException(); }
	public void createExplosion(Entity entity, DamageSource damageSource, ExplosionBehavior behavior, double x, double y, double z, float power, boolean createFire, World.ExplosionSourceType explosionSourceType, ParticleEffect smallParticle, ParticleEffect largeParticle, Pool<BlockParticleEffect> blockParticles, RegistryEntry<SoundEvent> soundEvent) { throw new UnsupportedOperationException(); }
	private Explosion.DestructionType getDestructionType(GameRule<Boolean> decayRule) { throw new UnsupportedOperationException(); }
	public void addSyncedBlockEvent(BlockPos pos, Block block, int type, int data) { throw new UnsupportedOperationException(); }
	private void processSyncedBlockEvents() { throw new UnsupportedOperationException(); }
	private boolean processBlockEvent(BlockEvent event) { throw new UnsupportedOperationException(); }
	public WorldTickScheduler<Block> getBlockTickScheduler() { throw new UnsupportedOperationException(); }
	public WorldTickScheduler<Fluid> getFluidTickScheduler() { throw new UnsupportedOperationException(); }
	public MinecraftServer getServer() { throw new UnsupportedOperationException(); }
	public PortalForcer getPortalForcer() { throw new UnsupportedOperationException(); }
	public StructureTemplateManager getStructureTemplateManager() { throw new UnsupportedOperationException(); }
	public <T extends ParticleEffect>int spawnParticles(T parameters, double x, double y, double z, int count, double offsetX, double offsetY, double offsetZ, double speed) { throw new UnsupportedOperationException(); }
	public <T extends ParticleEffect>int spawnParticles(T parameters, boolean force, boolean important, double x, double y, double z, int count, double offsetX, double offsetY, double offsetZ, double speed) { throw new UnsupportedOperationException(); }
	public <T extends ParticleEffect>boolean spawnParticles(ServerPlayerEntity viewer, T parameters, boolean force, boolean important, double x, double y, double z, int count, double offsetX, double offsetY, double offsetZ, double speed) { throw new UnsupportedOperationException(); }
	public final boolean sendToPlayerIfNearby(ServerPlayerEntity player, boolean force, double x, double y, double z, Packet<?> packet) { throw new UnsupportedOperationException(); }
	public Entity getEntityById(int id) { throw new UnsupportedOperationException(); }
	public Entity getEntityAnyDimension(UUID uuid) { throw new UnsupportedOperationException(); }
	public PlayerEntity getPlayerAnyDimension(UUID uuid) { throw new UnsupportedOperationException(); }
	public Entity getEntityOrDragonPart(int id) { throw new UnsupportedOperationException(); }
	public Collection<EnderDragonPart> getEnderDragonParts() { throw new UnsupportedOperationException(); }
	public BlockPos locateStructure(TagKey<Structure> structureTag, BlockPos pos, int radius, boolean skipReferencedStructures) { throw new UnsupportedOperationException(); }
	public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(Predicate<RegistryEntry<Biome>> predicate, BlockPos pos, int radius, int horizontalBlockCheckInterval, int verticalBlockCheckInterval) { throw new UnsupportedOperationException(); }
	public WorldBorder getWorldBorder() { throw new UnsupportedOperationException(); }
	public ServerRecipeManager getRecipeManager() { throw new UnsupportedOperationException(); }
	public TickManager getTickManager() { throw new UnsupportedOperationException(); }
	public boolean isSavingDisabled() { throw new UnsupportedOperationException(); }
	public PersistentStateManager getPersistentStateManager() { throw new UnsupportedOperationException(); }
	public MapState getMapState(MapIdComponent id) { throw new UnsupportedOperationException(); }
	public void putMapState(MapIdComponent id, MapState state) { throw new UnsupportedOperationException(); }
	public MapIdComponent increaseAndGetMapId() { throw new UnsupportedOperationException(); }
	public void setSpawnPoint(WorldProperties.SpawnPoint spawnPoint) { throw new UnsupportedOperationException(); }
	public WorldProperties.SpawnPoint getSpawnPoint() { throw new UnsupportedOperationException(); }
	public LongSet getForcedChunks() { throw new UnsupportedOperationException(); }
	public boolean setChunkForced(int x, int z, boolean forced) { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayers() { throw new UnsupportedOperationException(); }
	public void onBlockStateChanged(BlockPos pos, BlockState oldState, BlockState newState) { throw new UnsupportedOperationException(); }
	public PointOfInterestStorage getPointOfInterestStorage() { throw new UnsupportedOperationException(); }
	public boolean isNearOccupiedPointOfInterest(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isNearOccupiedPointOfInterest(ChunkSectionPos sectionPos) { throw new UnsupportedOperationException(); }
	public boolean isNearOccupiedPointOfInterest(BlockPos pos, int maxDistance) { throw new UnsupportedOperationException(); }
	public int getOccupiedPointOfInterestDistance(ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	public RaidManager getRaidManager() { throw new UnsupportedOperationException(); }
	public Raid getRaidAt(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean hasRaidAt(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void handleInteraction(EntityInteraction interaction, Entity entity, InteractionObserver observer) { throw new UnsupportedOperationException(); }
	public void dump(Path path) throws IOException { throw new UnsupportedOperationException(); }
	private static void dumpEntities(Writer writer, Iterable<Entity> entities) throws IOException { throw new UnsupportedOperationException(); }
	private void dumpBlockEntities(Writer writer) throws IOException { throw new UnsupportedOperationException(); }
	public void clearUpdatesInArea(BlockBox box) { throw new UnsupportedOperationException(); }
	public float getBrightness(Direction direction, boolean shaded) { throw new UnsupportedOperationException(); }
	public Iterable<Entity> iterateEntities() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean isFlat() { throw new UnsupportedOperationException(); }
	public long getSeed() { throw new UnsupportedOperationException(); }
	public EnderDragonFight getEnderDragonFight() { throw new UnsupportedOperationException(); }
	public ServerWorld toServerWorld() { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	private static <T>String getTopFive(Iterable<T> items, Function<T, String> classifier) { throw new UnsupportedOperationException(); }
	protected EntityLookup<Entity> getEntityLookup() { throw new UnsupportedOperationException(); }
	public void loadEntities(Stream<Entity> entities) { throw new UnsupportedOperationException(); }
	public void addEntities(Stream<Entity> entities) { throw new UnsupportedOperationException(); }
	public void disableTickSchedulers(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public void cacheStructures(Chunk chunk) { throw new UnsupportedOperationException(); }
	public PathNodeTypeCache getPathNodeTypeCache() { throw new UnsupportedOperationException(); }
	public void loadChunks(ChunkPos center, int radius) { throw new UnsupportedOperationException(); }
	public boolean shouldSpawnMonsters() { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean isChunkLoaded(long chunkPos) { throw new UnsupportedOperationException(); }
	public boolean isTickingFutureReady(long chunkPos) { throw new UnsupportedOperationException(); }
	public boolean shouldTickEntityAt(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldTickTestAt(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldTickBlockAt(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldTickChunkAt(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public boolean canFireSpread(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean canSpawnEntitiesAt(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public FeatureSet getEnabledFeatures() { throw new UnsupportedOperationException(); }
	public BrewingRecipeRegistry getBrewingRecipeRegistry() { throw new UnsupportedOperationException(); }
	public FuelRegistry getFuelRegistry() { throw new UnsupportedOperationException(); }
	public Random getOrCreateRandom(Identifier id) { throw new UnsupportedOperationException(); }
	public RandomSequencesState getRandomSequences() { throw new UnsupportedOperationException(); }
	public GameRules getGameRules() { throw new UnsupportedOperationException(); }
	public CrashReportSection addDetailsToCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	public int getSeaLevel() { throw new UnsupportedOperationException(); }
	public void loadBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public SubscriptionTracker getSubscriptionTracker() { throw new UnsupportedOperationException(); }
	public boolean isEnterableWithPortal(World destination) { throw new UnsupportedOperationException(); }
	public boolean isPvpEnabled() { throw new UnsupportedOperationException(); }
	public boolean areCommandBlocksEnabled() { throw new UnsupportedOperationException(); }
	public boolean areSpawnerBlocksEnabled() { throw new UnsupportedOperationException(); }
	final class ServerEntityHandler implements EntityHandler<Entity> {
		public void create(Entity entity) { throw new UnsupportedOperationException(); }
		public void destroy(Entity entity) { throw new UnsupportedOperationException(); }
		public void startTicking(Entity entity) { throw new UnsupportedOperationException(); }
		public void stopTicking(Entity entity) { throw new UnsupportedOperationException(); }
		public void startTracking(Entity entity) { throw new UnsupportedOperationException(); }
		public void stopTracking(Entity entity) { throw new UnsupportedOperationException(); }
		public void updateLoadStatus(Entity entity) { throw new UnsupportedOperationException(); }
	}
	public ServerWorld() {}
}
