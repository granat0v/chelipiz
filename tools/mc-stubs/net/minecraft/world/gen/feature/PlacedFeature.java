package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.SharedConstants;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.util.FeatureDebugLogger;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import org.apache.commons.lang3.mutable.MutableBoolean;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public record PlacedFeature(RegistryEntry<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> placementModifiers) {
	public static Codec<PlacedFeature> CODEC;
	public static Codec<RegistryEntry<PlacedFeature>> REGISTRY_CODEC;
	public static Codec<RegistryEntryList<PlacedFeature>> LIST_CODEC;
	public static Codec<List<RegistryEntryList<PlacedFeature>>> LISTS_CODEC;
	public boolean generateUnregistered(StructureWorldAccess world, ChunkGenerator generator, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean generate(StructureWorldAccess world, ChunkGenerator generator, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean generate(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
