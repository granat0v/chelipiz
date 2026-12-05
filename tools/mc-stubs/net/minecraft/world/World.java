package net.minecraft.world;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState;
import net.minecraft.network.packet.Packet;
import net.minecraft.particle.BlockParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ChunkLevelType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.function.LazyIterationConsumer;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.block.ChainRestrictedNeighborUpdater;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.*;
import net.minecraft.world.chunk.light.LightingProvider;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.entity.EntityLookup;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.explosion.ExplosionBehavior;
import net.minecraft.world.tick.TickManager;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class World implements WorldAccess, AutoCloseable, AttachmentTarget {
	public static Codec<RegistryKey<World>> CODEC;
	public static RegistryKey<World> OVERWORLD;
	public static RegistryKey<World> NETHER;
	public static RegistryKey<World> END;
	public static int HORIZONTAL_LIMIT;
	public static int MAX_UPDATE_DEPTH;
	public static int GENERATION_AREA_CHUNK_RADIUS;
	public static int MAX_LIGHT_LEVEL;
	public static int MAX_Y;
	public static int MIN_Y;
	private static int NEIGHBOR_UPDATE_FLAGS_MASK;
	private static int NIGHT_DARKNESS_THRESHOLD;
	private static double THUNDER_ACTIVE_THRESHOLD;
	private static double RAIN_ACTIVE_THRESHOLD;
	private static Pool<BlockParticleEffect> EXPLOSION_BLOCK_PARTICLES;
	protected List<BlockEntityTickInvoker> blockEntityTickers;
	protected ChainRestrictedNeighborUpdater neighborUpdater;
	private List<BlockEntityTickInvoker> pendingBlockEntityTickers;
	private boolean iteratingTickingBlockEntities;
	private Thread thread;
	private boolean debugWorld;
	private int ambientDarkness;
	protected int lcgBlockSeed;
	protected int lcgBlockSeedIncrement;
	protected float lastRainGradient;
	protected float rainGradient;
	protected float lastThunderGradient;
	protected float thunderGradient;
	public Random random;
	private Random threadSafeRandom;
	private RegistryEntry<DimensionType> dimensionEntry;
	protected MutableWorldProperties properties;
	private boolean isClient;
	private BiomeAccess biomeAccess;
	private RegistryKey<World> registryKey;
	private DynamicRegistryManager registryManager;
	private DamageSources damageSources;
	private PalettesFactory palettesFactory;
	private long tickOrder;
	public World(MutableWorldProperties properties, RegistryKey<World> registryRef, DynamicRegistryManager registryManager, RegistryEntry<DimensionType> dimensionEntry, boolean isClient, boolean debugWorld, long seed, int maxChainedNeighborUpdates) { throw new UnsupportedOperationException(); }
	public boolean isClient() { throw new UnsupportedOperationException(); }
	public MinecraftServer getServer() { throw new UnsupportedOperationException(); }
	public boolean isInBuildLimit(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isInGenerationArea(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isValid(BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isValidHorizontally(BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isChunkPosInGenerationArea(BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isInvalidVertically(int y) { throw new UnsupportedOperationException(); }
	public WorldChunk getWorldChunk(BlockPos pos) { throw new UnsupportedOperationException(); }
	public WorldChunk getChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public Chunk getChunk(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) { throw new UnsupportedOperationException(); }
	public boolean setBlockState(BlockPos pos, BlockState state, int flags) { throw new UnsupportedOperationException(); }
	public boolean setBlockState(BlockPos pos, BlockState state, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public void onBlockStateChanged(BlockPos pos, BlockState oldState, BlockState newState) { throw new UnsupportedOperationException(); }
	public boolean removeBlock(BlockPos pos, boolean move) { throw new UnsupportedOperationException(); }
	public boolean breakBlock(BlockPos pos, boolean drop, Entity breakingEntity, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public void addBlockBreakParticles(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean setBlockState(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public abstract void updateListeners(BlockPos pos, BlockState oldState, BlockState newState, int flags);
	public void scheduleBlockRerenderIfNeeded(BlockPos pos, BlockState old, BlockState updated) { throw new UnsupportedOperationException(); }
	public void updateNeighborsAlways(BlockPos pos, Block sourceBlock, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighborsExcept(BlockPos pos, Block sourceBlock, Direction direction, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockPos pos, Block sourceBlock, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, WireOrientation orientation, boolean notify) { throw new UnsupportedOperationException(); }
	public void replaceWithStateForNeighborUpdate(Direction direction, BlockPos pos, BlockPos neighborPos, BlockState neighborState, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public int getTopY(Heightmap.Type heightmap, int x, int z) { throw new UnsupportedOperationException(); }
	public LightingProvider getLightingProvider() { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isDay() { throw new UnsupportedOperationException(); }
	public boolean isNight() { throw new UnsupportedOperationException(); }
	public void playSound(Entity source, BlockPos pos, SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public abstract void playSound(Entity source, double x, double y, double z, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed);
	public void playSound(Entity source, double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch, long seed) { throw new UnsupportedOperationException(); }
	public abstract void playSoundFromEntity(Entity source, Entity entity, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed);
	public void playSound(Entity source, double x, double y, double z, SoundEvent sound, SoundCategory category) { throw new UnsupportedOperationException(); }
	public void playSound(Entity source, double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void playSound(Entity source, double x, double y, double z, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void playSoundFromEntity(Entity source, Entity entity, SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void playSoundAtBlockCenterClient(BlockPos pos, SoundEvent sound, SoundCategory category, float volume, float pitch, boolean useDistance) { throw new UnsupportedOperationException(); }
	public void playSoundFromEntityClient(Entity entity, SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void playSoundClient(double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch, boolean useDistance) { throw new UnsupportedOperationException(); }
	public void playSoundClient(SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void addParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addParticleClient(ParticleEffect parameters, boolean force, boolean canSpawnOnMinimal, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addImportantParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addImportantParticleClient(ParticleEffect parameters, boolean force, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addBlockEntityTicker(BlockEntityTickInvoker ticker) { throw new UnsupportedOperationException(); }
	public void tickBlockEntities() { throw new UnsupportedOperationException(); }
	public <T extends Entity>void tickEntity(Consumer<T> tickConsumer, T entity) { throw new UnsupportedOperationException(); }
	public boolean shouldUpdatePostDeath(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean shouldTickBlocksInChunk(long chunkPos) { throw new UnsupportedOperationException(); }
	public boolean shouldTickBlockPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void createExplosion(Entity entity, double x, double y, double z, float power, World.ExplosionSourceType explosionSourceType) { throw new UnsupportedOperationException(); }
	public void createExplosion(Entity entity, double x, double y, double z, float power, boolean createFire, World.ExplosionSourceType explosionSourceType) { throw new UnsupportedOperationException(); }
	public void createExplosion(Entity entity, DamageSource damageSource, ExplosionBehavior behavior, Vec3d pos, float power, boolean createFire, World.ExplosionSourceType explosionSourceType) { throw new UnsupportedOperationException(); }
	public void createExplosion(Entity entity, DamageSource damageSource, ExplosionBehavior behavior, double x, double y, double z, float power, boolean createFire, World.ExplosionSourceType explosionSourceType) { throw new UnsupportedOperationException(); }
	public abstract void createExplosion(Entity entity, DamageSource damageSource, ExplosionBehavior behavior, double x, double y, double z, float power, boolean createFire, World.ExplosionSourceType explosionSourceType, ParticleEffect smallParticle, ParticleEffect largeParticle, Pool<BlockParticleEffect> blockParticles, RegistryEntry<SoundEvent> soundEvent);
	public abstract String asString();
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void addBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void removeBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isPosLoaded(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isDirectionSolid(BlockPos pos, Entity entity, Direction direction) { throw new UnsupportedOperationException(); }
	public boolean isTopSolid(BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	public void calculateAmbientDarkness() { throw new UnsupportedOperationException(); }
	public void setMobSpawnOptions(boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	public abstract void setSpawnPoint(WorldProperties.SpawnPoint spawnPoint);
	public abstract WorldProperties.SpawnPoint getSpawnPoint();
	public WorldProperties.SpawnPoint ensureWithinBorder(WorldProperties.SpawnPoint spawnPoint) { throw new UnsupportedOperationException(); }
	protected void initWeatherGradients() { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public BlockView getChunkAsView(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public List<Entity> getOtherEntities(Entity except, Box box, Predicate<? super Entity> predicate) { throw new UnsupportedOperationException(); }
	public <T extends Entity>List<T> getEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate) { throw new UnsupportedOperationException(); }
	public <T extends Entity>void collectEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate, List<? super T> result) { throw new UnsupportedOperationException(); }
	public <T extends Entity>void collectEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate, List<? super T> result, int limit) { throw new UnsupportedOperationException(); }
	public <T extends Entity>boolean hasEntities(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate) { throw new UnsupportedOperationException(); }
	public List<Entity> getCrammedEntities(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	public abstract Entity getEntityById(int id);
	public Entity getEntity(UUID uuid) { throw new UnsupportedOperationException(); }
	public Entity getEntityAnyDimension(UUID uuid) { throw new UnsupportedOperationException(); }
	public PlayerEntity getPlayerAnyDimension(UUID uuid) { throw new UnsupportedOperationException(); }
	public abstract Collection<EnderDragonPart> getEnderDragonParts();
	public void markDirty(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void loadBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public long getTimeOfDay() { throw new UnsupportedOperationException(); }
	public boolean canEntityModifyAt(Entity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void sendEntityStatus(Entity entity, byte status) { throw new UnsupportedOperationException(); }
	public void sendEntityDamage(Entity entity, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void addSyncedBlockEvent(BlockPos pos, Block block, int type, int data) { throw new UnsupportedOperationException(); }
	public WorldProperties getLevelProperties() { throw new UnsupportedOperationException(); }
	public abstract TickManager getTickManager();
	public float getThunderGradient(float tickProgress) { throw new UnsupportedOperationException(); }
	public void setThunderGradient(float thunderGradient) { throw new UnsupportedOperationException(); }
	public float getRainGradient(float tickProgress) { throw new UnsupportedOperationException(); }
	public void setRainGradient(float rainGradient) { throw new UnsupportedOperationException(); }
	public boolean canHaveWeather() { throw new UnsupportedOperationException(); }
	public boolean isThundering() { throw new UnsupportedOperationException(); }
	public boolean isRaining() { throw new UnsupportedOperationException(); }
	public boolean hasRain(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Biome.Precipitation getPrecipitation(BlockPos pos) { throw new UnsupportedOperationException(); }
	public abstract MapState getMapState(MapIdComponent id);
	public void syncGlobalEvent(int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	public CrashReportSection addDetailsToCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	public abstract void setBlockBreakingInfo(int entityId, BlockPos pos, int progress);
	public void addFireworkParticle(double x, double y, double z, double velocityX, double velocityY, double velocityZ, List<FireworkExplosionComponent> explosions) { throw new UnsupportedOperationException(); }
	public abstract Scoreboard getScoreboard();
	public void updateComparators(BlockPos pos, Block block) { throw new UnsupportedOperationException(); }
	public int getAmbientDarkness() { throw new UnsupportedOperationException(); }
	public void setLightningTicksLeft(int lightningTicksLeft) { throw new UnsupportedOperationException(); }
	public void sendPacket(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public DimensionType getDimension() { throw new UnsupportedOperationException(); }
	public RegistryEntry<DimensionType> getDimensionEntry() { throw new UnsupportedOperationException(); }
	public RegistryKey<World> getRegistryKey() { throw new UnsupportedOperationException(); }
	public Random getRandom() { throw new UnsupportedOperationException(); }
	public boolean testBlockState(BlockPos pos, Predicate<BlockState> state) { throw new UnsupportedOperationException(); }
	public boolean testFluidState(BlockPos pos, Predicate<FluidState> state) { throw new UnsupportedOperationException(); }
	public abstract RecipeManager getRecipeManager();
	public BlockPos getRandomPosInChunk(int x, int y, int z, int yMask) { throw new UnsupportedOperationException(); }
	public boolean isSavingDisabled() { throw new UnsupportedOperationException(); }
	public BiomeAccess getBiomeAccess() { throw new UnsupportedOperationException(); }
	public final boolean isDebugWorld() { throw new UnsupportedOperationException(); }
	protected abstract EntityLookup<Entity> getEntityLookup();
	public long getTickOrder() { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	public DamageSources getDamageSources() { throw new UnsupportedOperationException(); }
	public abstract WorldEnvironmentAttributeAccess getEnvironmentAttributes();
	public abstract BrewingRecipeRegistry getBrewingRecipeRegistry();
	public abstract FuelRegistry getFuelRegistry();
	public int getBlockColor(BlockPos pos) { throw new UnsupportedOperationException(); }
	public PalettesFactory getPalettesFactory() { throw new UnsupportedOperationException(); }
	public enum ExplosionSourceType implements StringIdentifiable {
		NONE, BLOCK, MOB, TNT, TRIGGER;
		ExplosionSourceType() {}
		public static Codec<World.ExplosionSourceType> CODEC;
		private String id;
		ExplosionSourceType(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public World() {}
}
