package net.minecraft.client.world;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.client.gui.screen.CreditsScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.particle.BlockDustParticle;
import net.minecraft.client.particle.FireworksSparkParticle;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.EndLightFlashManager;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.sound.EndLightFlashSoundInstance;
import net.minecraft.client.sound.EntityTrackingSoundInstance;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.*;
import net.minecraft.item.map.MapState;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.packet.Packet;
import net.minecraft.particle.*;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.CuboidBlockIterator;
import net.minecraft.util.Util;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiler.ScopedProfiler;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.*;
import net.minecraft.world.attribute.AmbientParticle;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.ColorResolver;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.entity.ClientEntityManager;
import net.minecraft.world.entity.EntityHandler;
import net.minecraft.world.entity.EntityLookup;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.ExplosionBehavior;
import net.minecraft.world.tick.EmptyTickSchedulers;
import net.minecraft.world.tick.QueryableTickScheduler;
import net.minecraft.world.tick.TickManager;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.function.BooleanSupplier;

public class ClientWorld extends World implements DataCache.CacheContext<ClientWorld> {
	private static Logger LOGGER;
	public static Text QUITTING_MULTIPLAYER_TEXT;
	private static double PARTICLE_Y_OFFSET;
	private static double BREAK_PARTICLE_STEP;
	private static float PARTICLE_OFFSET;
	private static double DISTANCE_SOUND_THRESHOLD_SQ;
	private static int AMBIENT_TICK_INTERVAL;
	private static int AMBIENT_TICK_RANGE;
	public EntityList entityList;
	private ClientEntityManager<Entity> entityManager;
	private ClientPlayNetworkHandler networkHandler;
	private WorldRenderer worldRenderer;
	private WorldEventHandler worldEventHandler;
	private ClientWorld.Properties clientWorldProperties;
	private TickManager tickManager;
	private EndLightFlashManager endLightFlashManager;
	private MinecraftClient client;
	public List<AbstractClientPlayerEntity> players;
	public List<EnderDragonPart> enderDragonParts;
	private Map<MapIdComponent, MapState> mapStates;
	private int lightningTicksLeft;
	private Object2ObjectArrayMap<ColorResolver, BiomeColorCache> colorCache;
	private ClientChunkManager chunkManager;
	private Deque<Runnable> chunkUpdaters;
	private int simulationDistance;
	private PendingUpdateManager pendingUpdateManager;
	private Set<BlockEntity> blockEntities;
	private BlockParticleEffectsManager blockParticlesManager;
	private WorldBorder worldBorder;
	private WorldEnvironmentAttributeAccess environmentAttributeAccess;
	private int seaLevel;
	private boolean shouldTickTimeOfDay;
	private static Set<Item> BLOCK_MARKER_ITEMS;
	public void handlePlayerActionResponse(int sequence) { throw new UnsupportedOperationException(); }
	public void loadBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public Set<BlockEntity> getBlockEntities() { throw new UnsupportedOperationException(); }
	public void handleBlockUpdate(BlockPos pos, BlockState state, int flags) { throw new UnsupportedOperationException(); }
	public void processPendingUpdate(BlockPos pos, BlockState state, Vec3d playerPos) { throw new UnsupportedOperationException(); }
	public PendingUpdateManager getPendingUpdateManager() { throw new UnsupportedOperationException(); }
	public boolean setBlockState(BlockPos pos, BlockState state, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public ClientWorld(ClientPlayNetworkHandler networkHandler, ClientWorld.Properties properties, RegistryKey<World> registryRef, RegistryEntry<DimensionType> dimensionType, int loadDistance, int simulationDistance, WorldRenderer worldRenderer, boolean debugWorld, long seed, int seaLevel) { throw new UnsupportedOperationException(); }
	private WorldEnvironmentAttributeAccess.Builder addClientSideAttributes(WorldEnvironmentAttributeAccess.Builder builder) { throw new UnsupportedOperationException(); }
	public void enqueueChunkUpdate(Runnable updater) { throw new UnsupportedOperationException(); }
	public void runQueuedChunkUpdates() { throw new UnsupportedOperationException(); }
	public EndLightFlashManager getEndLightFlashManager() { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking) { throw new UnsupportedOperationException(); }
	private void tickTime() { throw new UnsupportedOperationException(); }
	public void setTime(long time, long timeOfDay, boolean shouldTickTimeOfDay) { throw new UnsupportedOperationException(); }
	public Iterable<Entity> getEntities() { throw new UnsupportedOperationException(); }
	public void tickEntities() { throw new UnsupportedOperationException(); }
	public boolean hasEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean shouldUpdatePostDeath(Entity entity) { throw new UnsupportedOperationException(); }
	public void tickEntity(Entity entity) { throw new UnsupportedOperationException(); }
	private void tickPassenger(Entity vehicle, Entity passenger) { throw new UnsupportedOperationException(); }
	public void unloadBlockEntities(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public void resetChunkColor(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void onChunkUnload(long sectionPos) { throw new UnsupportedOperationException(); }
	public void reloadColor() { throw new UnsupportedOperationException(); }
	public boolean isChunkLoaded(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public int getRegularEntityCount() { throw new UnsupportedOperationException(); }
	public void addEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void removeEntity(int entityId, Entity.RemovalReason removalReason) { throw new UnsupportedOperationException(); }
	public List<Entity> getCrammedEntities(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	public Entity getEntityById(int id) { throw new UnsupportedOperationException(); }
	public void disconnect(Text reasonText) { throw new UnsupportedOperationException(); }
	public void doRandomBlockDisplayTicks(int centerX, int centerY, int centerZ) { throw new UnsupportedOperationException(); }
	private Block getBlockParticle() { throw new UnsupportedOperationException(); }
	public void randomBlockDisplayTick(int centerX, int centerY, int centerZ, int radius, Random random, Block block, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	private void addParticle(BlockPos pos, BlockState state, ParticleEffect parameters, boolean solidBelow) { throw new UnsupportedOperationException(); }
	private void addParticle(BlockPos pos, ParticleEffect parameters, VoxelShape shape, double y) { throw new UnsupportedOperationException(); }
	private void addParticle(double minX, double maxX, double minZ, double maxZ, double y, ParticleEffect parameters) { throw new UnsupportedOperationException(); }
	public CrashReportSection addDetailsToCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	public void playSound(Entity source, double x, double y, double z, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) { throw new UnsupportedOperationException(); }
	public void playSoundFromEntity(Entity source, Entity entity, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) { throw new UnsupportedOperationException(); }
	public void playSoundFromEntityClient(Entity entity, SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void playSoundClient(SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void playSoundClient(double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch, boolean useDistance) { throw new UnsupportedOperationException(); }
	private void playSound(double x, double y, double z, SoundEvent event, SoundCategory category, float volume, float pitch, boolean useDistance, long seed) { throw new UnsupportedOperationException(); }
	public void addFireworkParticle(double x, double y, double z, double velocityX, double velocityY, double velocityZ, List<FireworkExplosionComponent> explosions) { throw new UnsupportedOperationException(); }
	public void sendPacket(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public WorldBorder getWorldBorder() { throw new UnsupportedOperationException(); }
	public RecipeManager getRecipeManager() { throw new UnsupportedOperationException(); }
	public TickManager getTickManager() { throw new UnsupportedOperationException(); }
	public WorldEnvironmentAttributeAccess getEnvironmentAttributes() { throw new UnsupportedOperationException(); }
	public QueryableTickScheduler<Block> getBlockTickScheduler() { throw new UnsupportedOperationException(); }
	public QueryableTickScheduler<Fluid> getFluidTickScheduler() { throw new UnsupportedOperationException(); }
	public ClientChunkManager getChunkManager() { throw new UnsupportedOperationException(); }
	public MapState getMapState(MapIdComponent id) { throw new UnsupportedOperationException(); }
	public void putClientsideMapState(MapIdComponent id, MapState state) { throw new UnsupportedOperationException(); }
	public Scoreboard getScoreboard() { throw new UnsupportedOperationException(); }
	public void updateListeners(BlockPos pos, BlockState oldState, BlockState newState, int flags) { throw new UnsupportedOperationException(); }
	public void scheduleBlockRerenderIfNeeded(BlockPos pos, BlockState old, BlockState updated) { throw new UnsupportedOperationException(); }
	public void scheduleBlockRenders(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void scheduleChunkRenders(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	public void setBlockBreakingInfo(int entityId, BlockPos pos, int progress) { throw new UnsupportedOperationException(); }
	public void syncGlobalEvent(int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	public void syncWorldEvent(Entity source, int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	public void addParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addParticleClient(ParticleEffect parameters, boolean force, boolean canSpawnOnMinimal, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addImportantParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addImportantParticleClient(ParticleEffect parameters, boolean force, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	private void addParticle(ParticleEffect particleEffect, boolean alwaysSpawn, boolean canSpawnOnMinimal, double x, double y, double z, double velX, double velY, double velZ) { throw new UnsupportedOperationException(); }
	private ParticlesMode getParticlesMode(boolean canSpawnOnMinimal) { throw new UnsupportedOperationException(); }
	public List<AbstractClientPlayerEntity> getPlayers() { throw new UnsupportedOperationException(); }
	public List<EnderDragonPart> getEnderDragonParts() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getGeneratorStoredBiome(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	private int getLightningTicksLeft() { throw new UnsupportedOperationException(); }
	public void setLightningTicksLeft(int lightningTicksLeft) { throw new UnsupportedOperationException(); }
	public float getBrightness(Direction direction, boolean shaded) { throw new UnsupportedOperationException(); }
	public int getColor(BlockPos pos, ColorResolver colorResolver) { throw new UnsupportedOperationException(); }
	public int calculateColor(BlockPos pos, ColorResolver colorResolver) { throw new UnsupportedOperationException(); }
	public void setSpawnPoint(WorldProperties.SpawnPoint spawnPoint) { throw new UnsupportedOperationException(); }
	public WorldProperties.SpawnPoint getSpawnPoint() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ClientWorld.Properties getLevelProperties() { throw new UnsupportedOperationException(); }
	public void emitGameEvent(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
	public Map<MapIdComponent, MapState> getMapStates() { throw new UnsupportedOperationException(); }
	public void putMapStates(Map<MapIdComponent, MapState> mapStates) { throw new UnsupportedOperationException(); }
	protected EntityLookup<Entity> getEntityLookup() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public void addBlockBreakParticles(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void spawnBlockBreakingParticle(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public void setSimulationDistance(int simulationDistance) { throw new UnsupportedOperationException(); }
	public int getSimulationDistance() { throw new UnsupportedOperationException(); }
	public FeatureSet getEnabledFeatures() { throw new UnsupportedOperationException(); }
	public BrewingRecipeRegistry getBrewingRecipeRegistry() { throw new UnsupportedOperationException(); }
	public FuelRegistry getFuelRegistry() { throw new UnsupportedOperationException(); }
	public void createExplosion(Entity entity, DamageSource damageSource, ExplosionBehavior behavior, double x, double y, double z, float power, boolean createFire, World.ExplosionSourceType explosionSourceType, ParticleEffect smallParticle, ParticleEffect largeParticle, Pool<BlockParticleEffect> blockParticles, RegistryEntry<SoundEvent> soundEvent) { throw new UnsupportedOperationException(); }
	public int getSeaLevel() { throw new UnsupportedOperationException(); }
	public int getBlockColor(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void registerForCleaning(DataCache<ClientWorld, ?> dataCache) { throw new UnsupportedOperationException(); }
	public void addBlockParticleEffects(Vec3d center, float radius, int blockCount, Pool<BlockParticleEffect> particles) { throw new UnsupportedOperationException(); }
	final class ClientEntityHandler implements EntityHandler<Entity> {
		public void create(Entity entity) { throw new UnsupportedOperationException(); }
		public void destroy(Entity entity) { throw new UnsupportedOperationException(); }
		public void startTicking(Entity entity) { throw new UnsupportedOperationException(); }
		public void stopTicking(Entity entity) { throw new UnsupportedOperationException(); }
		public void startTracking(Entity entity) { throw new UnsupportedOperationException(); }
		public void stopTracking(Entity entity) { throw new UnsupportedOperationException(); }
		public void updateLoadStatus(Entity entity) { throw new UnsupportedOperationException(); }
	}
	public static class Properties implements MutableWorldProperties {
		private boolean hardcore;
		private boolean flatWorld;
		private WorldProperties.SpawnPoint position;
		private long time;
		private long timeOfDay;
		private boolean raining;
		private Difficulty difficulty;
		private boolean difficultyLocked;
		public Properties(Difficulty difficulty, boolean hardcore, boolean flatWorld) { throw new UnsupportedOperationException(); }
		public WorldProperties.SpawnPoint getSpawnPoint() { throw new UnsupportedOperationException(); }
		public long getTime() { throw new UnsupportedOperationException(); }
		public long getTimeOfDay() { throw new UnsupportedOperationException(); }
		public void setTime(long time) { throw new UnsupportedOperationException(); }
		public void setTimeOfDay(long timeOfDay) { throw new UnsupportedOperationException(); }
		public void setSpawnPoint(WorldProperties.SpawnPoint spawnPoint) { throw new UnsupportedOperationException(); }
		public boolean isThundering() { throw new UnsupportedOperationException(); }
		public boolean isRaining() { throw new UnsupportedOperationException(); }
		public void setRaining(boolean raining) { throw new UnsupportedOperationException(); }
		public boolean isHardcore() { throw new UnsupportedOperationException(); }
		public Difficulty getDifficulty() { throw new UnsupportedOperationException(); }
		public boolean isDifficultyLocked() { throw new UnsupportedOperationException(); }
		public void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) { throw new UnsupportedOperationException(); }
		public void setDifficulty(Difficulty difficulty) { throw new UnsupportedOperationException(); }
		public void setDifficultyLocked(boolean difficultyLocked) { throw new UnsupportedOperationException(); }
		public double getSkyDarknessHeight(HeightLimitView world) { throw new UnsupportedOperationException(); }
		public float getVoidDarknessRange() { throw new UnsupportedOperationException(); }
		public Properties() {}
	}
	public ClientWorld() {}
}
