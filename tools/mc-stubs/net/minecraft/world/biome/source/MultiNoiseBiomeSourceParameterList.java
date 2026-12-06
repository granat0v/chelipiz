package net.minecraft.world.biome.source;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.biome.source.util.VanillaBiomeParameters;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MultiNoiseBiomeSourceParameterList {
	public static Codec<MultiNoiseBiomeSourceParameterList> CODEC;
	public static Codec<RegistryEntry<MultiNoiseBiomeSourceParameterList>> REGISTRY_CODEC;
	private MultiNoiseBiomeSourceParameterList.Preset preset;
	private MultiNoiseUtil.Entries<RegistryEntry<Biome>> entries;
	public MultiNoiseBiomeSourceParameterList(MultiNoiseBiomeSourceParameterList.Preset preset, RegistryEntryLookup<Biome> biomeLookup) { throw new UnsupportedOperationException(); }
	public MultiNoiseUtil.Entries<RegistryEntry<Biome>> getEntries() { throw new UnsupportedOperationException(); }
	public static Map<MultiNoiseBiomeSourceParameterList.Preset, MultiNoiseUtil.Entries<RegistryKey<Biome>>> getPresetToEntriesMap() { throw new UnsupportedOperationException(); }
	public record Preset(Identifier id, MultiNoiseBiomeSourceParameterList.Preset.BiomeSourceFunction biomeSourceFunction) {
		public static MultiNoiseBiomeSourceParameterList.Preset NETHER;
		public static MultiNoiseBiomeSourceParameterList.Preset OVERWORLD;
		static Map<Identifier, MultiNoiseBiomeSourceParameterList.Preset> BY_IDENTIFIER;
		public static Codec<MultiNoiseBiomeSourceParameterList.Preset> CODEC;
		static <T>MultiNoiseUtil.Entries<T> getOverworldEntries(Function<RegistryKey<Biome>, T> biomeEntryGetter) { throw new UnsupportedOperationException(); }
		public Stream<RegistryKey<Biome>> biomeStream() { throw new UnsupportedOperationException(); }
		interface BiomeSourceFunction {
			<T>MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> biomeEntryGetter);
		}
	}
	public MultiNoiseBiomeSourceParameterList() {}
}
