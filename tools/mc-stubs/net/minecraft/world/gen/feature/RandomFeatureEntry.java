package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;

public class RandomFeatureEntry {
	public static Codec<RandomFeatureEntry> CODEC;
	public RegistryEntry<PlacedFeature> feature;
	public float chance;
	public RandomFeatureEntry(RegistryEntry<PlacedFeature> feature, float chance) { throw new UnsupportedOperationException(); }
	public boolean generate(StructureWorldAccess world, ChunkGenerator chunkGenerator, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public RandomFeatureEntry() {}
}
