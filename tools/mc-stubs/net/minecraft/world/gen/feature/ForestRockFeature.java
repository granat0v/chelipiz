package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class ForestRockFeature extends Feature<SingleStateFeatureConfig> {
	private static int BOULDER_ITERATIONS;
	private static int MIN_Y_OFFSET_FROM_BOTTOM;
	public ForestRockFeature(Codec<SingleStateFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<SingleStateFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public ForestRockFeature() {}
}
