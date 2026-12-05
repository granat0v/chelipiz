package net.minecraft.world.gen.trunk;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import java.util.List;
import java.util.function.BiConsumer;

public class UpwardsBranchingTrunkPlacer extends TrunkPlacer {
	public static MapCodec<UpwardsBranchingTrunkPlacer> CODEC;
	private IntProvider extraBranchSteps;
	private float placeBranchPerLogProbability;
	private IntProvider extraBranchLength;
	private RegistryEntryList<Block> canGrowThrough;
	public UpwardsBranchingTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight, IntProvider extraBranchSteps, float placeBranchPerLogProbability, IntProvider extraBranchLength, RegistryEntryList<Block> canGrowThrough) { throw new UnsupportedOperationException(); }
	protected TrunkPlacerType<?> getType() { throw new UnsupportedOperationException(); }
	public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private void generateExtraBranch(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, TreeFeatureConfig config, List<FoliagePlacer.TreeNode> nodes, BlockPos.Mutable pos, int baseY, Direction direction, int startOffset, int steps) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public UpwardsBranchingTrunkPlacer() {}
}
