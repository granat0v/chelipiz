package net.minecraft.world.gen.foliage;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;

public class LargeOakFoliagePlacer extends BlobFoliagePlacer {
	public static MapCodec<LargeOakFoliagePlacer> CODEC;
	public LargeOakFoliagePlacer(IntProvider radius, IntProvider offset, int height) { throw new UnsupportedOperationException(); }
	protected FoliagePlacerType<?> getType() { throw new UnsupportedOperationException(); }
	protected void generate(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, FoliagePlacer.TreeNode treeNode, int foliageHeight, int radius, int offset) { throw new UnsupportedOperationException(); }
	protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) { throw new UnsupportedOperationException(); }
	public LargeOakFoliagePlacer() {}
}
