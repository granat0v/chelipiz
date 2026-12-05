package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.stream.Stream;

public record ConfiguredFeature<FC, F>(F feature, FC config) {
	public static Codec<ConfiguredFeature<?, ?>> CODEC;
	public static Codec<RegistryEntry<ConfiguredFeature<?, ?>>> REGISTRY_CODEC;
	public static Codec<RegistryEntryList<ConfiguredFeature<?, ?>>> LIST_CODEC;
	public boolean generate(StructureWorldAccess world, ChunkGenerator chunkGenerator, Random random, BlockPos origin) { throw new UnsupportedOperationException(); }
	public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
