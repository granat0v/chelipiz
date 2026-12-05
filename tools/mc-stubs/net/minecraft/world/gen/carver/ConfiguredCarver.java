package net.minecraft.world.gen.carver;

import com.mojang.serialization.Codec;
import net.minecraft.SharedConstants;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.chunk.AquiferSampler;
import java.util.function.Function;

public record ConfiguredCarver<WC>(Carver<WC> carver, WC config) {
	public static Codec<ConfiguredCarver<?>> CODEC;
	public static Codec<RegistryEntry<ConfiguredCarver<?>>> REGISTRY_CODEC;
	public static Codec<RegistryEntryList<ConfiguredCarver<?>>> LIST_CODEC;
	public boolean shouldCarve(Random random) { throw new UnsupportedOperationException(); }
	public boolean carve(CarverContext context, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Random random, AquiferSampler aquiferSampler, ChunkPos pos, CarvingMask mask) { throw new UnsupportedOperationException(); }
}
