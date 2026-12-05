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

public class WeepingVinesFeature extends Feature<DefaultFeatureConfig> {
	private static int VINE_AGE_MIN;
	private static int VINE_AGE_MAX;
	private static int WART_SPREAD_ATTEMPTS;
	private static int VINE_SPREAD_ATTEMPTS;
	private static Direction[] DIRECTIONS;
	public WeepingVinesFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void generateNetherWartBlocksInArea(WorldAccess world, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void generateVinesInArea(WorldAccess world, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void generateVineColumn(WorldAccess world, Random random, BlockPos.Mutable pos, int length, int minAge, int maxAge) { throw new UnsupportedOperationException(); }
	public WeepingVinesFeature() {}
}
