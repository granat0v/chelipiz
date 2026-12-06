package net.minecraft.world.biome.source;

import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.biome.source.util.VanillaBiomeParameters;
import net.minecraft.world.gen.densityfunction.DensityFunctions;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class MultiNoiseBiomeSource extends BiomeSource {
	private static MapCodec<RegistryEntry<Biome>> BIOME_CODEC;
	public static MapCodec<MultiNoiseUtil.Entries<RegistryEntry<Biome>>> CUSTOM_CODEC;
	private static MapCodec<RegistryEntry<MultiNoiseBiomeSourceParameterList>> PRESET_CODEC;
	public static MapCodec<MultiNoiseBiomeSource> CODEC;
	private Either<MultiNoiseUtil.Entries<RegistryEntry<Biome>>, RegistryEntry<MultiNoiseBiomeSourceParameterList>> biomeEntries;
	public MultiNoiseBiomeSource(Either<MultiNoiseUtil.Entries<RegistryEntry<Biome>>, RegistryEntry<MultiNoiseBiomeSourceParameterList>> biomeEntries) { throw new UnsupportedOperationException(); }
	public static MultiNoiseBiomeSource create(MultiNoiseUtil.Entries<RegistryEntry<Biome>> biomeEntries) { throw new UnsupportedOperationException(); }
	public static MultiNoiseBiomeSource create(RegistryEntry<MultiNoiseBiomeSourceParameterList> parameterList) { throw new UnsupportedOperationException(); }
	private MultiNoiseUtil.Entries<RegistryEntry<Biome>> getBiomeEntries() { throw new UnsupportedOperationException(); }
	protected Stream<RegistryEntry<Biome>> biomeStream() { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends BiomeSource> getCodec() { throw new UnsupportedOperationException(); }
	public boolean matchesInstance(RegistryKey<MultiNoiseBiomeSourceParameterList> parameterList) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiomeAtPoint(MultiNoiseUtil.NoiseValuePoint point) { throw new UnsupportedOperationException(); }
	public void addDebugInfo(List<String> info, BlockPos pos, MultiNoiseUtil.MultiNoiseSampler noiseSampler) { throw new UnsupportedOperationException(); }
	public MultiNoiseBiomeSource() {}
}
