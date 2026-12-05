package net.minecraft.world.gen.chunk;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.structure.StructureSet;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.FixedBiomeSource;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.placement.StructurePlacementCalculator;
import net.minecraft.world.gen.noise.NoiseConfig;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class FlatChunkGenerator extends ChunkGenerator {
	public static MapCodec<FlatChunkGenerator> CODEC;
	private FlatChunkGeneratorConfig config;
	public FlatChunkGenerator(FlatChunkGeneratorConfig config) { throw new UnsupportedOperationException(); }
	public StructurePlacementCalculator createStructurePlacementCalculator(RegistryWrapper<StructureSet> structureSetRegistry, NoiseConfig noiseConfig, long seed) { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends ChunkGenerator> getCodec() { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorConfig getConfig() { throw new UnsupportedOperationException(); }
	public void buildSurface(ChunkRegion region, StructureAccessor structures, NoiseConfig noiseConfig, Chunk chunk) { throw new UnsupportedOperationException(); }
	public int getSpawnHeight(HeightLimitView world) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Chunk> populateNoise(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	public int getHeight(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	public VerticalBlockSample getColumnSample(int x, int z, HeightLimitView world, NoiseConfig noiseConfig) { throw new UnsupportedOperationException(); }
	public void appendDebugHudText(List<String> text, NoiseConfig noiseConfig, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void carve(ChunkRegion chunkRegion, long seed, NoiseConfig noiseConfig, BiomeAccess biomeAccess, StructureAccessor structureAccessor, Chunk chunk) { throw new UnsupportedOperationException(); }
	public void populateEntities(ChunkRegion region) { throw new UnsupportedOperationException(); }
	public int getMinimumY() { throw new UnsupportedOperationException(); }
	public int getWorldHeight() { throw new UnsupportedOperationException(); }
	public int getSeaLevel() { throw new UnsupportedOperationException(); }
	public FlatChunkGenerator() {}
}
