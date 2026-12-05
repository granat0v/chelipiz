package net.minecraft.world.gen.noise;

import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.noise.InterpolatedNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
import net.minecraft.world.gen.surfacebuilder.SurfaceBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class NoiseConfig {
	public RandomSplitter randomDeriver;
	private RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersRegistry;
	private NoiseRouter noiseRouter;
	private MultiNoiseUtil.MultiNoiseSampler multiNoiseSampler;
	private SurfaceBuilder surfaceBuilder;
	private RandomSplitter aquiferRandomDeriver;
	private RandomSplitter oreRandomDeriver;
	private Map<RegistryKey<DoublePerlinNoiseSampler.NoiseParameters>, DoublePerlinNoiseSampler> noises;
	private Map<Identifier, RandomSplitter> randomDerivers;
	public static NoiseConfig create(RegistryEntryLookup.RegistryLookup registryLookup, RegistryKey<ChunkGeneratorSettings> chunkGeneratorSettingsKey, long legacyWorldSeed) { throw new UnsupportedOperationException(); }
	public static NoiseConfig create(ChunkGeneratorSettings chunkGeneratorSettings, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, long legacyWorldSeed) { throw new UnsupportedOperationException(); }
	public NoiseConfig(ChunkGeneratorSettings chunkGeneratorSettings, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, long seed) { throw new UnsupportedOperationException(); }
	public DoublePerlinNoiseSampler getOrCreateSampler(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersKey) { throw new UnsupportedOperationException(); }
	public RandomSplitter getOrCreateRandomDeriver(Identifier id) { throw new UnsupportedOperationException(); }
	public NoiseRouter getNoiseRouter() { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.MultiNoiseSampler getMultiNoiseSampler() { throw new UnsupportedOperationException(); }
	public SurfaceBuilder getSurfaceBuilder() { throw new UnsupportedOperationException(); }
	public RandomSplitter getAquiferRandomDeriver() { throw new UnsupportedOperationException(); }
	public RandomSplitter getOreRandomDeriver() { throw new UnsupportedOperationException(); }
	public NoiseConfig() {}
}
