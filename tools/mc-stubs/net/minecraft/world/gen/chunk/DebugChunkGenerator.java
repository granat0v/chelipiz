package net.minecraft.world.gen.chunk;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.FixedBiomeSource;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.noise.NoiseConfig;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class DebugChunkGenerator extends ChunkGenerator {
	public static MapCodec<DebugChunkGenerator> CODEC;
	private static int BLOCK_UPDATE_FLAGS;
	private static List<BlockState> BLOCK_STATES;
	private static int X_SIDE_LENGTH;
	private static int Z_SIDE_LENGTH;
	protected static BlockState AIR;
	protected static BlockState BARRIER;
	public static int BLOCK_STATE_Y;
	public static int BARRIER_Y;
	public DebugChunkGenerator(RegistryEntry.Reference<Biome> biomeEntry) { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends ChunkGenerator> getCodec() { throw new UnsupportedOperationException(); }
	public void buildSurface(ChunkRegion region, StructureAccessor structures, NoiseConfig noiseConfig, Chunk chunk) { throw new UnsupportedOperationException(); }
	public void generateFeatures(StructureWorldAccess world, Chunk chunk, StructureAccessor structureAccessor) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> populateNoise(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	public int getHeight(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	public VerticalBlockSample getColumnSample(int x, int z, HeightLimitView world, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	public void appendDebugHudText(List<String> text, NoiseConfig noiseConfig, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static BlockState getBlockState(int x, int z) { throw new UnsupportedOperationException(); }
	public void carve(ChunkRegion chunkRegion, long seed, NoiseConfig noiseConfig, BiomeAccess biomeAccess, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	public void populateEntities(ChunkRegion region) { throw new UnsupportedOperationException(); }
	public int getMinimumY() { throw new UnsupportedOperationException(); }
	public int getWorldHeight() { throw new UnsupportedOperationException(); }
	public int getSeaLevel() { throw new UnsupportedOperationException(); }
	public DebugChunkGenerator() {}
}
