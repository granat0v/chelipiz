package net.minecraft.world.dimension;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.chunk.ChunkGenerator;

public record DimensionOptions(RegistryEntry<DimensionType> dimensionTypeEntry, ChunkGenerator chunkGenerator) {
	public static Codec<DimensionOptions> CODEC;
	public static RegistryKey<DimensionOptions> OVERWORLD;
	public static RegistryKey<DimensionOptions> NETHER;
	public static RegistryKey<DimensionOptions> END;
}
