package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.AbstractPlantStemBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class TwistingVinesFeature extends Feature<TwistingVinesFeatureConfig> {
	private static int VINE_AGE_MIN;
	private static int VINE_AGE_MAX;
	public TwistingVinesFeature(Codec<TwistingVinesFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<TwistingVinesFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static boolean canGenerate(WorldAccess world, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	public static void generateVineColumn(WorldAccess world, Random random, BlockPos.Mutable pos, int maxLength, int minAge, int maxAge) { throw new UnsupportedOperationException(); }
	private static boolean isNotSuitable(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public TwistingVinesFeature() {}
}
