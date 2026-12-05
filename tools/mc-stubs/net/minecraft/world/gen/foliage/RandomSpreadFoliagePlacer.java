package net.minecraft.world.gen.foliage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;

public class RandomSpreadFoliagePlacer extends FoliagePlacer {
	public static MapCodec<RandomSpreadFoliagePlacer> CODEC;
	private IntProvider foliageHeight;
	private int leafPlacementAttempts;
	public RandomSpreadFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider foliageHeight, int leafPlacementAttempts) { throw new UnsupportedOperationException(); }
	protected FoliagePlacerType<?> getType() { throw new UnsupportedOperationException(); }
	protected void generate(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, FoliagePlacer.TreeNode treeNode, int foliageHeight, int radius, int offset) { throw new UnsupportedOperationException(); }
	public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) { throw new UnsupportedOperationException(); }
	public RandomSpreadFoliagePlacer() {}
}
