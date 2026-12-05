package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class IcebergFeature extends Feature<SingleStateFeatureConfig> {
	public IcebergFeature(Codec<SingleStateFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<SingleStateFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void generateHollowCore(Random random, WorldAccess world, int aboveWaterFactor, int aboveWaterHeight, BlockPos pos, boolean isSmall, int scanRadius, double rotationAngle, int snowLayerThickness) { throw new UnsupportedOperationException(); }
	private void carveHollowSection(int radius, int y, BlockPos pos, WorldAccess world, boolean placeWater, double angle, BlockPos coreOffset, int scanRadius, int snowLayerThickness) { throw new UnsupportedOperationException(); }
	private void clearSnowAbove(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void placeAt(WorldAccess world, Random random, BlockPos pos, int height, int offsetX, int offsetY, int offsetZ, int radius, int scanRadius, boolean isSmall, int snowLayerThickness, double rotationAngle, boolean placeSnow, BlockState iceState) { throw new UnsupportedOperationException(); }
	private void placeBlockOrSnow(BlockPos pos, WorldAccess world, Random random, int heightRemaining, int height, boolean lessSnow, boolean placeSnow, BlockState iceState) { throw new UnsupportedOperationException(); }
	private int decreaseValueNearTop(int y, int height, int value) { throw new UnsupportedOperationException(); }
	private double calcUnderwaterDistance(int x, int z, BlockPos pos, int radius, Random random) { throw new UnsupportedOperationException(); }
	private double getDistance(int x, int z, BlockPos pos, int divisor1, int divisor2, double angle) { throw new UnsupportedOperationException(); }
	private int calcAboveWaterRadiusRandom(Random random, int y, int height, int factor) { throw new UnsupportedOperationException(); }
	private int calcAboveWaterRadius(int y, int height, int factor) { throw new UnsupportedOperationException(); }
	private int calcBelowWaterRadius(Random random, int y, int height, int factor) { throw new UnsupportedOperationException(); }
	private static boolean isSnowOrIce(BlockState state) { throw new UnsupportedOperationException(); }
	private boolean isAirBelow(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void removeFloatingBlocks(WorldAccess world, BlockPos pos, int factor, int height, boolean isSmall, int scanRadius) { throw new UnsupportedOperationException(); }
	public IcebergFeature() {}
}
