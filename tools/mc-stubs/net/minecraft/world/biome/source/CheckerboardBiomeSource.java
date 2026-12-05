package net.minecraft.world.biome.source;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import java.util.stream.Stream;

public class CheckerboardBiomeSource extends BiomeSource {
	public static MapCodec<CheckerboardBiomeSource> CODEC;
	private RegistryEntryList<Biome> biomeArray;
	private int gridSize;
	private int scale;
	public CheckerboardBiomeSource(RegistryEntryList<Biome> biomes, int size) { throw new UnsupportedOperationException(); }
	protected Stream<RegistryEntry<Biome>> biomeStream() { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends BiomeSource> getCodec() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) { throw new UnsupportedOperationException(); }
	public CheckerboardBiomeSource() {}
}
