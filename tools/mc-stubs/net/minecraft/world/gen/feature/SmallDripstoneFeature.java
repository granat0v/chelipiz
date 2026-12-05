package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.DripstoneHelper;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.Optional;

public class SmallDripstoneFeature extends Feature<SmallDripstoneFeatureConfig> {
	public SmallDripstoneFeature(Codec<SmallDripstoneFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<SmallDripstoneFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static Optional<Direction> getDirection(WorldAccess world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static void generateDripstoneBlocks(WorldAccess world, Random random, BlockPos pos, SmallDripstoneFeatureConfig config) { throw new UnsupportedOperationException(); }
	public SmallDripstoneFeature() {}
}
