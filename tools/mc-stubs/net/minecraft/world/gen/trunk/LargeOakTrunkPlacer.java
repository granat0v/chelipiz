package net.minecraft.world.gen.trunk;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

public class LargeOakTrunkPlacer extends TrunkPlacer {
	public static MapCodec<LargeOakTrunkPlacer> CODEC;
	private static double GOLDEN_RATIO;
	private static double BRANCH_COUNT_FACTOR;
	private static double BRANCH_SLOPE_FACTOR;
	private static double BRANCH_SPREAD_FACTOR;
	public LargeOakTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) { throw new UnsupportedOperationException(); }
	protected TrunkPlacerType<?> getType() { throw new UnsupportedOperationException(); }
	public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private boolean makeOrCheckBranch(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos startPos, BlockPos branchPos, boolean make, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private int getLongestSide(BlockPos offset) { throw new UnsupportedOperationException(); }
	private Direction.Axis getLogAxis(BlockPos branchStart, BlockPos branchEnd) { throw new UnsupportedOperationException(); }
	private boolean isHighEnough(int treeHeight, int height) { throw new UnsupportedOperationException(); }
	private void makeBranches(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int treeHeight, BlockPos startPos, List<LargeOakTrunkPlacer.BranchPosition> branchPositions, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private static float shouldGenerateBranch(int treeHeight, int height) { throw new UnsupportedOperationException(); }
	static class BranchPosition {
		public FoliagePlacer.TreeNode node;
		private int endY;
		public BranchPosition(BlockPos pos, int endY) { throw new UnsupportedOperationException(); }
		public int getEndY() { throw new UnsupportedOperationException(); }
		public BranchPosition() {}
	}
	public LargeOakTrunkPlacer() {}
}
