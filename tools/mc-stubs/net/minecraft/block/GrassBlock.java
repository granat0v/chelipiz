package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.RandomPatchFeatureConfig;
import net.minecraft.world.gen.feature.VegetationPlacedFeatures;
import java.util.List;
import java.util.Optional;

public class GrassBlock extends SpreadableBlock implements Fertilizable {
	public static MapCodec<GrassBlock> CODEC;
	public MapCodec<GrassBlock> getCodec() { throw new UnsupportedOperationException(); }
	public GrassBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Fertilizable.FertilizableType getFertilizableType() { throw new UnsupportedOperationException(); }
	public GrassBlock() {}
}
