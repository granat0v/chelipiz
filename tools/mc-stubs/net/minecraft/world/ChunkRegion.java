package net.minecraft.world;

import com.mojang.logging.LogUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.Util;
import net.minecraft.util.collection.BoundedRegionArray;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.attribute.EnvironmentAttributeAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.*;
import net.minecraft.world.chunk.light.LightingProvider;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.MultiTickScheduler;
import net.minecraft.world.tick.QueryableTickScheduler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ChunkRegion implements StructureWorldAccess {
	private static Logger LOGGER;
	private static Identifier WORLDGEN_REGION_RANDOM_ID;
	private static String DUMMY_BLOCK_ENTITY_ID;
	private BoundedRegionArray<AbstractChunkHolder> chunks;
	private Chunk centerChunk;
	private ServerWorld world;
	private long seed;
	private WorldProperties levelProperties;
	private Random random;
	private DimensionType dimension;
	private MultiTickScheduler<Block> blockTickScheduler;
	private MultiTickScheduler<Fluid> fluidTickScheduler;
	private BiomeAccess biomeAccess;
	private ChunkGenerationStep generationStep;
	private Supplier<String> currentlyGeneratingStructureName;
	private AtomicLong tickOrder;
	public ChunkRegion(ServerWorld world, BoundedRegionArray<AbstractChunkHolder> chunks, ChunkGenerationStep generationStep, Chunk centerChunk) { throw new UnsupportedOperationException(); }
	public boolean needsBlending(ChunkPos chunkPos, int checkRadius) { throw new UnsupportedOperationException(); }
	public ChunkPos getCenterPos() { throw new UnsupportedOperationException(); }
	public void setCurrentlyGeneratingStructureName(Supplier<String> structureName) { throw new UnsupportedOperationException(); }
	public Chunk getChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public Chunk getChunk(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) { throw new UnsupportedOperationException(); }
	public boolean isChunkLoaded(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlayerEntity getClosestPlayer(double x, double y, double z, double maxDistance, Predicate<Entity> targetPredicate) { throw new UnsupportedOperationException(); }
	public int getAmbientDarkness() { throw new UnsupportedOperationException(); }
	public BiomeAccess getBiomeAccess() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getGeneratorStoredBiome(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public float getBrightness(Direction direction, boolean shaded) { throw new UnsupportedOperationException(); }
	public LightingProvider getLightingProvider() { throw new UnsupportedOperationException(); }
	public boolean breakBlock(BlockPos pos, boolean drop, Entity breakingEntity, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isValidForSetBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean setBlockState(BlockPos pos, BlockState state, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	private void markBlockForPostProcessing(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean spawnEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean removeBlock(BlockPos pos, boolean move) { throw new UnsupportedOperationException(); }
	public WorldBorder getWorldBorder() { throw new UnsupportedOperationException(); }
	public boolean isClient() { throw new UnsupportedOperationException(); }
	public ServerWorld toServerWorld() { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	public FeatureSet getEnabledFeatures() { throw new UnsupportedOperationException(); }
	public WorldProperties getLevelProperties() { throw new UnsupportedOperationException(); }
	public LocalDifficulty getLocalDifficulty(BlockPos pos) { throw new UnsupportedOperationException(); }
	public MinecraftServer getServer() { throw new UnsupportedOperationException(); }
	public ChunkManager getChunkManager() { throw new UnsupportedOperationException(); }
	public long getSeed() { throw new UnsupportedOperationException(); }
	public QueryableTickScheduler<Block> getBlockTickScheduler() { throw new UnsupportedOperationException(); }
	public QueryableTickScheduler<Fluid> getFluidTickScheduler() { throw new UnsupportedOperationException(); }
	public int getSeaLevel() { throw new UnsupportedOperationException(); }
	public Random getRandom() { throw new UnsupportedOperationException(); }
	public int getTopY(Heightmap.Type heightmap, int x, int z) { throw new UnsupportedOperationException(); }
	public void playSound(Entity source, BlockPos pos, SoundEvent sound, SoundCategory category, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void addParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void syncWorldEvent(Entity source, int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	public void emitGameEvent(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
	public DimensionType getDimension() { throw new UnsupportedOperationException(); }
	public boolean testBlockState(BlockPos pos, Predicate<BlockState> state) { throw new UnsupportedOperationException(); }
	public boolean testFluidState(BlockPos pos, Predicate<FluidState> state) { throw new UnsupportedOperationException(); }
	public <T extends Entity>List<T> getEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate) { throw new UnsupportedOperationException(); }
	public List<Entity> getOtherEntities(Entity except, Box box, Predicate<? super Entity> predicate) { throw new UnsupportedOperationException(); }
	public List<PlayerEntity> getPlayers() { throw new UnsupportedOperationException(); }
	public int getBottomY() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public long getTickOrder() { throw new UnsupportedOperationException(); }
	public EnvironmentAttributeAccess getEnvironmentAttributes() { throw new UnsupportedOperationException(); }
	public ChunkRegion() {}
}
