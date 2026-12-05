package net.minecraft.world.gen.foliage;

import com.mojang.datafixers.Products.P2;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.block.BlockState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.feature.TreeFeatureConfig;

public abstract class FoliagePlacer {
	public static Codec<FoliagePlacer> TYPE_CODEC;
	protected IntProvider radius;
	protected IntProvider offset;
	protected static <P extends FoliagePlacer>P2<Mu<P>, IntProvider, IntProvider> fillFoliagePlacerFields(Instance<P> instance) { throw new UnsupportedOperationException(); }
	public FoliagePlacer(IntProvider radius, IntProvider offset) { throw new UnsupportedOperationException(); }
	protected abstract FoliagePlacerType<?> getType();
	public void generate(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, FoliagePlacer.TreeNode treeNode, int foliageHeight, int radius) { throw new UnsupportedOperationException(); }
	protected abstract void generate(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, FoliagePlacer.TreeNode treeNode, int foliageHeight, int radius, int offset);
	public abstract int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config);
	public int getRandomRadius(Random random, int baseHeight) { throw new UnsupportedOperationException(); }
	private int getRandomOffset(Random random) { throw new UnsupportedOperationException(); }
	protected abstract boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk);
	protected boolean isPositionInvalid(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) { throw new UnsupportedOperationException(); }
	protected void generateSquare(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, BlockPos centerPos, int radius, int y, boolean giantTrunk) { throw new UnsupportedOperationException(); }
	protected final void generateSquareWithHangingLeaves(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, BlockPos centerPos, int radius, int y, boolean giantTrunk, float hangingLeavesChance, float hangingLeavesExtensionChance) { throw new UnsupportedOperationException(); }
	private static boolean placeFoliageBlock(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, float chance, BlockPos origin, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	protected static boolean placeFoliageBlock(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, BlockPos pos) { throw new UnsupportedOperationException(); }
	public interface BlockPlacer {
		void placeBlock(BlockPos pos, BlockState state);
		boolean hasPlacedBlock(BlockPos pos);
	}
	public static final class TreeNode {
		private BlockPos center;
		private int foliageRadius;
		private boolean giantTrunk;
		public TreeNode(BlockPos center, int foliageRadius, boolean giantTrunk) { throw new UnsupportedOperationException(); }
		public BlockPos getCenter() { throw new UnsupportedOperationException(); }
		public int getFoliageRadius() { throw new UnsupportedOperationException(); }
		public boolean isGiantTrunk() { throw new UnsupportedOperationException(); }
		public TreeNode() {}
	}
	public FoliagePlacer() {}
}
