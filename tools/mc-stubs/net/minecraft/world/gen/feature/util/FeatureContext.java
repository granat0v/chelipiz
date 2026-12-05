package net.minecraft.world.gen.feature.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.FeatureConfig;
import java.util.Optional;

public class FeatureContext<FC> {
	private Optional<ConfiguredFeature<?, ?>> feature;
	private StructureWorldAccess world;
	private ChunkGenerator generator;
	private Random random;
	private BlockPos origin;
	private FC config;
	public FeatureContext(Optional<ConfiguredFeature<?, ?>> feature, StructureWorldAccess world, ChunkGenerator generator, Random random, BlockPos origin, FC config) { throw new UnsupportedOperationException(); }
	public Optional<ConfiguredFeature<?, ?>> getFeature() { throw new UnsupportedOperationException(); }
	public StructureWorldAccess getWorld() { throw new UnsupportedOperationException(); }
	public ChunkGenerator getGenerator() { throw new UnsupportedOperationException(); }
	public Random getRandom() { throw new UnsupportedOperationException(); }
	public BlockPos getOrigin() { throw new UnsupportedOperationException(); }
	public FC getConfig() { throw new UnsupportedOperationException(); }
	public FeatureContext() {}
}
