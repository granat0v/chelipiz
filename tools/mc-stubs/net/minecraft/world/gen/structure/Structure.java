package net.minecraft.world.gen.structure;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.structure.StructurePiecesList;
import net.minecraft.structure.StructureStart;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.Finishable;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import net.minecraft.world.*;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.StructureTerrainAdaptation;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.noise.NoiseConfig;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class Structure {
	public static Codec<Structure> STRUCTURE_CODEC;
	public static Codec<RegistryEntry<Structure>> ENTRY_CODEC;
	protected Structure.Config config;
	public static <S extends Structure>RecordCodecBuilder<S, Structure.Config> configCodecBuilder(Instance<S> instance) { throw new UnsupportedOperationException(); }
	public static <S extends Structure>MapCodec<S> createCodec(Function<Structure.Config, S> featureCreator) { throw new UnsupportedOperationException(); }
	public Structure(Structure.Config config) { throw new UnsupportedOperationException(); }
	public RegistryEntryList<Biome> getValidBiomes() { throw new UnsupportedOperationException(); }
	public Map<SpawnGroup, StructureSpawns> getStructureSpawns() { throw new UnsupportedOperationException(); }
	public GenerationStep.Feature getFeatureGenerationStep() { throw new UnsupportedOperationException(); }
	public StructureTerrainAdaptation getTerrainAdaptation() { throw new UnsupportedOperationException(); }
	public BlockBox expandBoxIfShouldAdaptNoise(BlockBox box) { throw new UnsupportedOperationException(); }
	public StructureStart createStructureStart(RegistryEntry<Structure> structure, RegistryKey<World> dimension, DynamicRegistryManager dynamicRegistryManager, ChunkGenerator chunkGenerator, BiomeSource biomeSource, NoiseConfig noiseConfig, StructureTemplateManager structureTemplateManager, long seed, ChunkPos chunkPos, int references, HeightLimitView world, Predicate<RegistryEntry<Biome>> validBiomes) { throw new UnsupportedOperationException(); }
	protected static Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context, Heightmap.Type heightmap, Consumer<StructurePiecesCollector> generator) { throw new UnsupportedOperationException(); }
	private static boolean isBiomeValid(Structure.StructurePosition result, Structure.Context context) { throw new UnsupportedOperationException(); }
	public void postPlace(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox box, ChunkPos chunkPos, StructurePiecesList pieces) { throw new UnsupportedOperationException(); }
	private static int[] getCornerHeights(Structure.Context context, int x, int width, int z, int height) { throw new UnsupportedOperationException(); }
	public static int getAverageCornerHeights(Structure.Context context, int x, int width, int z, int height) { throw new UnsupportedOperationException(); }
	protected static int getMinCornerHeight(Structure.Context context, int width, int height) { throw new UnsupportedOperationException(); }
	protected static int getMinCornerHeight(Structure.Context context, int x, int z, int width, int height) { throw new UnsupportedOperationException(); }
	protected BlockPos getShiftedPos(Structure.Context context, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected abstract Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context);
	public Optional<Structure.StructurePosition> getValidStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	public abstract StructureType<?> getType();
	public record Config(RegistryEntryList<Biome> biomes, Map<SpawnGroup, StructureSpawns> spawnOverrides, GenerationStep.Feature step, StructureTerrainAdaptation terrainAdaptation) {
		static Structure.Config DEFAULT;
		public static MapCodec<Structure.Config> CODEC;
		public static class Builder {
			private RegistryEntryList<Biome> biomes;
			private Map<SpawnGroup, StructureSpawns> spawnOverrides;
			private GenerationStep.Feature step;
			private StructureTerrainAdaptation terrainAdaptation;
			public Builder(RegistryEntryList<Biome> biomes) { throw new UnsupportedOperationException(); }
			public Structure.Config.Builder spawnOverrides(Map<SpawnGroup, StructureSpawns> spawnOverrides) { throw new UnsupportedOperationException(); }
			public Structure.Config.Builder step(GenerationStep.Feature step) { throw new UnsupportedOperationException(); }
			public Structure.Config.Builder terrainAdaptation(StructureTerrainAdaptation terrainAdaptation) { throw new UnsupportedOperationException(); }
			public Structure.Config build() { throw new UnsupportedOperationException(); }
			public Builder() {}
		}
	}
	public record Context(DynamicRegistryManager dynamicRegistryManager, ChunkGenerator chunkGenerator, BiomeSource biomeSource, NoiseConfig noiseConfig, StructureTemplateManager structureTemplateManager, ChunkRandom random, long seed, ChunkPos chunkPos, HeightLimitView world, Predicate<RegistryEntry<Biome>> biomePredicate) {
		private static ChunkRandom createChunkRandom(long seed, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	}
	public record StructurePosition(BlockPos position, Either<Consumer<StructurePiecesCollector>, StructurePiecesCollector> generator) {
		public StructurePiecesCollector generate() { throw new UnsupportedOperationException(); }
	}
	public Structure() {}
}
