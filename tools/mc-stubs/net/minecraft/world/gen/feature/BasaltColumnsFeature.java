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
import org.jspecify.annotations.Nullable;

public class BasaltColumnsFeature extends Feature<BasaltColumnsFeatureConfig> {
	private static ImmutableList<Block> CANNOT_REPLACE_BLOCKS;
	private static int DENSE_COLUMN_RADIUS;
	private static int DENSE_COLUMN_ATTEMPTS;
	private static int SPARSE_COLUMN_RADIUS;
	private static int SPARSE_COLUMN_ATTEMPTS;
	public BasaltColumnsFeature(Codec<BasaltColumnsFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<BasaltColumnsFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private boolean placeBasaltColumn(WorldAccess world, int seaLevel, BlockPos pos, int height, int reach) { throw new UnsupportedOperationException(); }
	private static BlockPos moveDownToGround(WorldAccess world, int seaLevel, BlockPos.Mutable mutablePos, int distance) { throw new UnsupportedOperationException(); }
	private static boolean canPlaceAt(WorldAccess world, int seaLevel, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	private static BlockPos moveUpToAir(WorldAccess world, BlockPos.Mutable mutablePos, int distance) { throw new UnsupportedOperationException(); }
	private static boolean isAirOrLavaOcean(WorldAccess world, int seaLevel, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BasaltColumnsFeature() {}
}
