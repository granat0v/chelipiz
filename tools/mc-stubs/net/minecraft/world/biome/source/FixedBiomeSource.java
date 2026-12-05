package net.minecraft.world.biome.source;

import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import org.jspecify.annotations.Nullable;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class FixedBiomeSource extends BiomeSource implements BiomeAccess.Storage {
	public static MapCodec<FixedBiomeSource> CODEC;
	private RegistryEntry<Biome> biome;
	public FixedBiomeSource(RegistryEntry<Biome> biome) { throw new UnsupportedOperationException(); }
	protected Stream<RegistryEntry<Biome>> biomeStream() { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends BiomeSource> getCodec() { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(int x, int y, int z, int radius, int blockCheckInterval, Predicate<RegistryEntry<Biome>> predicate, Random random, boolean returnFirst, MultiNoiseUtil.MultiNoiseSampler noiseSampler) { throw new UnsupportedOperationException(); }
	public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(BlockPos origin, int radius, int horizontalBlockCheckInterval, int verticalBlockCheckInterval, Predicate<RegistryEntry<Biome>> predicate, MultiNoiseUtil.MultiNoiseSampler noiseSampler, WorldView world) { throw new UnsupportedOperationException(); }
	public Set<RegistryEntry<Biome>> getBiomesInArea(int x, int y, int z, int radius, MultiNoiseUtil.MultiNoiseSampler sampler) { throw new UnsupportedOperationException(); }
	public FixedBiomeSource() {}
}
