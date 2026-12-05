package net.minecraft.world.gen.chunk;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Suppliers;
import com.google.common.collect.Sets;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.RandomSeed;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.SpawnHelper;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.GenerationSettings;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.biome.source.BiomeSupplier;
import net.minecraft.world.chunk.BelowZeroRetrogen;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ProtoChunk;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.StructureWeightSampler;
import net.minecraft.world.gen.carver.CarverContext;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
import net.minecraft.world.gen.densityfunction.DensityFunctions;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.gen.noise.NoiseRouter;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class NoiseChunkGenerator extends ChunkGenerator {
	public static MapCodec<NoiseChunkGenerator> CODEC;
	private static BlockState AIR;
	private static int CARVER_SEARCH_RADIUS;
	private RegistryEntry<ChunkGeneratorSettings> settings;
	private Supplier<AquiferSampler.FluidLevelSampler> fluidLevelSampler;
	public NoiseChunkGenerator(BiomeSource biomeSource, RegistryEntry<ChunkGeneratorSettings> settings) { throw new UnsupportedOperationException(); }
	private static AquiferSampler.FluidLevelSampler createFluidLevelSampler(ChunkGeneratorSettings settings) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> populateBiomes(NoiseConfig noiseConfig, Blender blender, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	private void populateBiomes(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	private ChunkNoiseSampler createChunkNoiseSampler(Chunk chunk, StructureAccessor world, Blender blender, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends ChunkGenerator> getCodec() { throw new UnsupportedOperationException(); }
	public RegistryEntry<ChunkGeneratorSettings> getSettings() { throw new UnsupportedOperationException(); }
	public boolean matchesSettings(RegistryKey<ChunkGeneratorSettings> settingsKey) { throw new UnsupportedOperationException(); }
	public int getHeight(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	public VerticalBlockSample getColumnSample(int x, int z, HeightLimitView world, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	public void appendDebugHudText(List<String> text, NoiseConfig noiseConfig, BlockPos pos) { throw new UnsupportedOperationException(); }
	private OptionalInt sampleHeightmap(HeightLimitView world, NoiseConfig noiseConfig, int x, int z, MutableObject<VerticalBlockSample> columnSample, Predicate<BlockState> stopPredicate) { throw new UnsupportedOperationException(); }
	public void buildSurface(ChunkRegion region, StructureAccessor structures, NoiseConfig noiseConfig, Chunk chunk) { throw new UnsupportedOperationException(); }
	public void buildSurface(Chunk chunk, HeightContext heightContext, NoiseConfig noiseConfig, StructureAccessor structureAccessor, BiomeAccess biomeAccess, Registry<Biome> biomeRegistry, Blender blender) { throw new UnsupportedOperationException(); }
	public void carve(ChunkRegion chunkRegion, long seed, NoiseConfig noiseConfig, BiomeAccess biomeAccess, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> populateNoise(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	private Chunk populateNoise(Blender blender, StructureAccessor structureAccessor, NoiseConfig noiseConfig, Chunk chunk, int minimumCellY, int cellCount) { throw new UnsupportedOperationException(); }
	private BlockState getBlockState(ChunkNoiseSampler noiseSampler, int x, int y, int z, BlockState state) { throw new UnsupportedOperationException(); }
	public int getWorldHeight() { throw new UnsupportedOperationException(); }
	public int getSeaLevel() { throw new UnsupportedOperationException(); }
	public int getMinimumY() { throw new UnsupportedOperationException(); }
	public void populateEntities(ChunkRegion region) { throw new UnsupportedOperationException(); }
	public NoiseChunkGenerator() {}
}
