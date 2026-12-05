package net.minecraft.world;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.SpawnSettings;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.structure.NetherFortressStructure;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.gen.structure.StructureKeys;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

public final class SpawnHelper {
	private static Logger LOGGER;
	private static int MIN_SPAWN_DISTANCE;
	public static int SPAWN_RANGE;
	public static int MAX_SPAWN_DISTANCE;
	public static int SPAWN_RANGE_DIAGONAL;
	static int CHUNK_AREA;
	private static float WATER_AMBIENT_SPAWN_REDUCTION_CHANCE;
	private static SpawnGroup[] SPAWNABLE_GROUPS;
	public SpawnHelper() { throw new UnsupportedOperationException(); }
	public static SpawnHelper.Info setupSpawn(int spawningChunkCount, Iterable<Entity> entities, SpawnHelper.ChunkSource chunkSource, SpawnDensityCapper densityCapper) { throw new UnsupportedOperationException(); }
	static Biome getBiomeDirectly(BlockPos pos, Chunk chunk) { throw new UnsupportedOperationException(); }
	public static List<SpawnGroup> collectSpawnableGroups(SpawnHelper.Info info, boolean spawnAnimals, boolean spawnMonsters, boolean rare) { throw new UnsupportedOperationException(); }
	public static void spawn(ServerWorld world, WorldChunk chunk, SpawnHelper.Info info, List<SpawnGroup> spawnableGroups) { throw new UnsupportedOperationException(); }
	public static void spawnEntitiesInChunk(SpawnGroup group, ServerWorld world, WorldChunk chunk, SpawnHelper.Checker checker, SpawnHelper.Runner runner) { throw new UnsupportedOperationException(); }
	public static void spawnEntitiesInChunk(SpawnGroup group, ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void spawnEntitiesInChunk(SpawnGroup group, ServerWorld world, Chunk chunk, BlockPos pos, SpawnHelper.Checker checker, SpawnHelper.Runner runner) { throw new UnsupportedOperationException(); }
	private static boolean isAcceptableSpawnPosition(ServerWorld world, Chunk chunk, BlockPos.Mutable pos, double squaredDistance) { throw new UnsupportedOperationException(); }
	private static boolean canSpawn(ServerWorld world, SpawnGroup group, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnSettings.SpawnEntry spawnEntry, BlockPos.Mutable pos, double squaredDistance) { throw new UnsupportedOperationException(); }
	private static MobEntity createMob(ServerWorld world, EntityType<?> type) { throw new UnsupportedOperationException(); }
	private static boolean isValidSpawn(ServerWorld world, MobEntity entity, double squaredDistance) { throw new UnsupportedOperationException(); }
	private static Optional<SpawnSettings.SpawnEntry> pickRandomSpawnEntry(ServerWorld world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnGroup spawnGroup, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean containsSpawnEntry(ServerWorld world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnGroup spawnGroup, SpawnSettings.SpawnEntry spawnEntry, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Pool<SpawnSettings.SpawnEntry> getSpawnEntries(ServerWorld world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnGroup spawnGroup, BlockPos pos, RegistryEntry<Biome> biomeEntry) { throw new UnsupportedOperationException(); }
	public static boolean shouldUseNetherFortressSpawns(BlockPos pos, ServerWorld world, SpawnGroup spawnGroup, StructureAccessor structureAccessor) { throw new UnsupportedOperationException(); }
	private static BlockPos getRandomPosInChunkSection(World world, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public static boolean isClearForSpawn(BlockView blockView, BlockPos pos, BlockState state, FluidState fluidState, EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	public static void populateEntities(ServerWorldAccess world, RegistryEntry<Biome> biomeEntry, ChunkPos chunkPos, Random random) { throw new UnsupportedOperationException(); }
	private static BlockPos getEntitySpawnPos(WorldView world, EntityType<?> entityType, int x, int z) { throw new UnsupportedOperationException(); }
	public interface Checker {
		boolean test(EntityType<?> type, BlockPos pos, Chunk chunk);
	}
	public interface ChunkSource {
		void query(long pos, Consumer<WorldChunk> chunkConsumer);
	}
	public static class Info {
		private int spawningChunkCount;
		private Object2IntOpenHashMap<SpawnGroup> groupToCount;
		private GravityField densityField;
		private Object2IntMap<SpawnGroup> groupToCountView;
		private SpawnDensityCapper densityCapper;
		private BlockPos cachedPos;
		private EntityType<?> cachedEntityType;
		private double cachedDensityMass;
		public Info(int spawningChunkCount, Object2IntOpenHashMap<SpawnGroup> groupToCount, GravityField densityField, SpawnDensityCapper densityCapper) { throw new UnsupportedOperationException(); }
		private boolean test(EntityType<?> type, BlockPos pos, Chunk chunk) { throw new UnsupportedOperationException(); }
		private void run(MobEntity entity, Chunk chunk) { throw new UnsupportedOperationException(); }
		public int getSpawningChunkCount() { throw new UnsupportedOperationException(); }
		public Object2IntMap<SpawnGroup> getGroupToCount() { throw new UnsupportedOperationException(); }
		boolean isBelowCap(SpawnGroup group) { throw new UnsupportedOperationException(); }
		boolean canSpawn(SpawnGroup group, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
		public Info() {}
	}
	public interface Runner {
		void run(MobEntity entity, Chunk chunk);
	}
}
