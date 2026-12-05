package net.minecraft.world.gen.trunk;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class CherryTrunkPlacer extends TrunkPlacer {
	private static Codec<UniformIntProvider> BRANCH_START_OFFSET_FROM_TOP_CODEC;
	public static MapCodec<CherryTrunkPlacer> CODEC;
	private IntProvider branchCount;
	private IntProvider branchHorizontalLength;
	private UniformIntProvider branchStartOffsetFromTop;
	private UniformIntProvider secondBranchStartOffsetFromTop;
	private IntProvider branchEndOffsetFromTop;
	public CherryTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight, IntProvider branchCount, IntProvider branchHorizontalLength, UniformIntProvider branchStartOffsetFromTop, IntProvider branchEndOffsetFromTop) { throw new UnsupportedOperationException(); }
	protected TrunkPlacerType<?> getType() { throw new UnsupportedOperationException(); }
	public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private FoliagePlacer.TreeNode generateBranch(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config, Function<BlockState, BlockState> withAxisFunction, Direction direction, int branchStartOffset, boolean branchBelowHeight, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	public CherryTrunkPlacer() {}
}
