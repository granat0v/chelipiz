package net.minecraft.world.gen.feature;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class DeltaFeature extends Feature<DeltaFeatureConfig> {
	private static ImmutableList<Block> CANNOT_REPLACE_BLOCKS;
	private static Direction[] DIRECTIONS;
	private static double DELTA_SCALE;
	public DeltaFeature(Codec<DeltaFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DeltaFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static boolean canPlace(WorldAccess world, BlockPos pos, DeltaFeatureConfig config) { throw new UnsupportedOperationException(); }
	public DeltaFeature() {}
}
