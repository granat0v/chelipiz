package net.minecraft.world.gen.surfacebuilder;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.carver.CarverContext;
import net.minecraft.world.gen.chunk.BlockColumn;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.gen.noise.NoiseParametersKeys;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Function;

public class SurfaceBuilder {
	private static int TERRACOTTA_BAND_COUNT;
	private static BlockState WHITE_TERRACOTTA;
	private static BlockState ORANGE_TERRACOTTA;
	private static BlockState TERRACOTTA;
	private static BlockState YELLOW_TERRACOTTA;
	private static BlockState BROWN_TERRACOTTA;
	private static BlockState RED_TERRACOTTA;
	private static BlockState LIGHT_GRAY_TERRACOTTA;
	private static BlockState PACKED_ICE;
	private static BlockState SNOW_BLOCK;
	private BlockState defaultState;
	private int seaLevel;
	private BlockState[] terracottaBands;
	private DoublePerlinNoiseSampler terracottaBandsOffsetNoise;
	private DoublePerlinNoiseSampler badlandsPillarNoise;
	private DoublePerlinNoiseSampler badlandsPillarRoofNoise;
	private DoublePerlinNoiseSampler badlandsSurfaceNoise;
	private DoublePerlinNoiseSampler icebergPillarNoise;
	private DoublePerlinNoiseSampler icebergPillarRoofNoise;
	private DoublePerlinNoiseSampler icebergSurfaceNoise;
	private RandomSplitter randomDeriver;
	private DoublePerlinNoiseSampler surfaceNoise;
	private DoublePerlinNoiseSampler surfaceSecondaryNoise;
	public SurfaceBuilder(NoiseConfig noiseConfig, BlockState defaultState, int seaLevel, RandomSplitter randomDeriver) { throw new UnsupportedOperationException(); }
	public void buildSurface(NoiseConfig noiseConfig, BiomeAccess biomeAccess, Registry<Biome> biomeRegistry, boolean useLegacyRandom, HeightContext heightContext, Chunk chunk, ChunkNoiseSampler chunkNoiseSampler, MaterialRules.MaterialRule materialRule) { throw new UnsupportedOperationException(); }
	protected int sampleRunDepth(int blockX, int blockZ) { throw new UnsupportedOperationException(); }
	protected double sampleSecondaryDepth(int blockX, int blockZ) { throw new UnsupportedOperationException(); }
	private boolean isDefaultBlock(BlockState state) { throw new UnsupportedOperationException(); }
	public int getSeaLevel() { throw new UnsupportedOperationException(); }
	public Optional<BlockState> applyMaterialRule(MaterialRules.MaterialRule rule, CarverContext context, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Chunk chunk, ChunkNoiseSampler chunkNoiseSampler, BlockPos pos, boolean hasFluid) { throw new UnsupportedOperationException(); }
	private void placeBadlandsPillar(BlockColumn column, int x, int z, int surfaceY, HeightLimitView chunk) { throw new UnsupportedOperationException(); }
	private void placeIceberg(int minY, Biome biome, BlockColumn column, BlockPos.Mutable mutablePos, int x, int z, int surfaceY) { throw new UnsupportedOperationException(); }
	private static BlockState[] createTerracottaBands(Random random) { throw new UnsupportedOperationException(); }
	private static void addTerracottaBands(Random random, BlockState[] bands, int minBandSize, BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState getTerracottaBlock(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public SurfaceBuilder() {}
}
