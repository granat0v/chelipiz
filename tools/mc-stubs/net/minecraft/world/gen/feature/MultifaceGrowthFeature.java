package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.List;

public class MultifaceGrowthFeature extends Feature<MultifaceGrowthFeatureConfig> {
	public MultifaceGrowthFeature(Codec<MultifaceGrowthFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<MultifaceGrowthFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public static boolean generate(StructureWorldAccess world, BlockPos pos, BlockState state, MultifaceGrowthFeatureConfig config, Random random, List<Direction> directions) { throw new UnsupportedOperationException(); }
	private static boolean isAirOrWater(BlockState state) { throw new UnsupportedOperationException(); }
	public MultifaceGrowthFeature() {}
}
