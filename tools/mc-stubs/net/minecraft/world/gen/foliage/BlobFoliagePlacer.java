package net.minecraft.world.gen.foliage;

import com.mojang.datafixers.Products.P3;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;

public class BlobFoliagePlacer extends FoliagePlacer {
	public static MapCodec<BlobFoliagePlacer> CODEC;
	protected int height;
	protected static <P extends BlobFoliagePlacer>P3<Mu<P>, IntProvider, IntProvider, Integer> createCodec(Instance<P> builder) { throw new UnsupportedOperationException(); }
	public BlobFoliagePlacer(IntProvider radius, IntProvider offset, int height) { throw new UnsupportedOperationException(); }
	protected FoliagePlacerType<?> getType() { throw new UnsupportedOperationException(); }
	protected void generate(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, FoliagePlacer.TreeNode treeNode, int foliageHeight, int radius, int offset) { throw new UnsupportedOperationException(); }
	public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) { throw new UnsupportedOperationException(); }
	public BlobFoliagePlacer() {}
}
