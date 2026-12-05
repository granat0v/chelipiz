package net.minecraft.world.biome.source;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import java.util.stream.Stream;

public class TheEndBiomeSource extends BiomeSource {
	private static double HIGHLANDS_EROSION_THRESHOLD;
	private static double MIDLANDS_EROSION_THRESHOLD;
	private static double SMALL_ISLANDS_EROSION_THRESHOLD;
	private static long CENTER_ISLAND_RADIUS_SQUARED;
	public static MapCodec<TheEndBiomeSource> CODEC;
	private RegistryEntry<Biome> centerBiome;
	private RegistryEntry<Biome> highlandsBiome;
	private RegistryEntry<Biome> midlandsBiome;
	private RegistryEntry<Biome> smallIslandsBiome;
	private RegistryEntry<Biome> barrensBiome;
	public static TheEndBiomeSource createVanilla(RegistryEntryLookup<Biome> biomeLookup) { throw new UnsupportedOperationException(); }
	public TheEndBiomeSource(RegistryEntry<Biome> centerBiome, RegistryEntry<Biome> highlandsBiome, RegistryEntry<Biome> midlandsBiome, RegistryEntry<Biome> smallIslandsBiome, RegistryEntry<Biome> barrensBiome) { throw new UnsupportedOperationException(); }
	protected Stream<RegistryEntry<Biome>> biomeStream() { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends BiomeSource> getCodec() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) { throw new UnsupportedOperationException(); }
	public TheEndBiomeSource() {}
}
