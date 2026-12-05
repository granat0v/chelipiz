package net.minecraft.world.gen.carver;

import net.minecraft.block.BlockState;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;
import java.util.Optional;
import java.util.function.Function;

public class CarverContext extends HeightContext {
	private DynamicRegistryManager registryManager;
	private ChunkNoiseSampler chunkNoiseSampler;
	private NoiseConfig noiseConfig;
	private MaterialRules.MaterialRule materialRule;
	public CarverContext(NoiseChunkGenerator noiseChunkGenerator, DynamicRegistryManager registryManager, HeightLimitView heightLimitView, ChunkNoiseSampler chunkNoiseSampler, NoiseConfig noiseConfig, MaterialRules.MaterialRule materialRule) { throw new UnsupportedOperationException(); }
	public Optional<BlockState> applyMaterialRule(Function<BlockPos, RegistryEntry<Biome>> posToBiome, Chunk chunk, BlockPos pos, boolean hasFluid) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	public NoiseConfig getNoiseConfig() { throw new UnsupportedOperationException(); }
	public CarverContext() {}
}
