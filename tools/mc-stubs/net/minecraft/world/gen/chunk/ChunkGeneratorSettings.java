package net.minecraft.world.gen.chunk;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.biome.source.util.VanillaBiomeParameters;
import net.minecraft.world.gen.densityfunction.DensityFunctions;
import net.minecraft.world.gen.noise.NoiseRouter;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;
import net.minecraft.world.gen.surfacebuilder.VanillaSurfaceRules;
import java.util.List;

public record ChunkGeneratorSettings(GenerationShapeConfig generationShapeConfig, BlockState defaultBlock, BlockState defaultFluid, NoiseRouter noiseRouter, MaterialRules.MaterialRule surfaceRule, List<MultiNoiseUtil.NoiseHypercube> spawnTarget, int seaLevel, boolean mobGenerationDisabled, boolean aquifers, boolean oreVeins, boolean usesLegacyRandom) {
	public static Codec<ChunkGeneratorSettings> CODEC;
	public static Codec<RegistryEntry<ChunkGeneratorSettings>> REGISTRY_CODEC;
	public static RegistryKey<ChunkGeneratorSettings> OVERWORLD;
	public static RegistryKey<ChunkGeneratorSettings> LARGE_BIOMES;
	public static RegistryKey<ChunkGeneratorSettings> AMPLIFIED;
	public static RegistryKey<ChunkGeneratorSettings> NETHER;
	public static RegistryKey<ChunkGeneratorSettings> END;
	public static RegistryKey<ChunkGeneratorSettings> CAVES;
	public static RegistryKey<ChunkGeneratorSettings> FLOATING_ISLANDS;
	public boolean hasAquifers() { throw new UnsupportedOperationException(); }
	public ChunkRandom.RandomProvider getRandomProvider() { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<ChunkGeneratorSettings> registerable) { throw new UnsupportedOperationException(); }
	public static ChunkGeneratorSettings createMissingSettings() { throw new UnsupportedOperationException(); }
	private static ChunkGeneratorSettings createEndSettings(Registerable<?> registerable) { throw new UnsupportedOperationException(); }
	private static ChunkGeneratorSettings createNetherSettings(Registerable<?> registerable) { throw new UnsupportedOperationException(); }
	private static ChunkGeneratorSettings createSurfaceSettings(Registerable<?> registerable, boolean amplified, boolean largeBiomes) { throw new UnsupportedOperationException(); }
	private static ChunkGeneratorSettings createCavesSettings(Registerable<?> registerable) { throw new UnsupportedOperationException(); }
	private static ChunkGeneratorSettings createFloatingIslandsSettings(Registerable<?> registerable) { throw new UnsupportedOperationException(); }
}
