package net.minecraft.world.gen.trunk;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import java.util.List;
import java.util.function.BiConsumer;

public class GiantTrunkPlacer extends TrunkPlacer {
	public static MapCodec<GiantTrunkPlacer> CODEC;
	public GiantTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) { throw new UnsupportedOperationException(); }
	protected TrunkPlacerType<?> getType() { throw new UnsupportedOperationException(); }
	public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private void setLog(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos.Mutable tmpPos, TreeFeatureConfig config, BlockPos startPos, int dx, int dy, int dz) { throw new UnsupportedOperationException(); }
	public GiantTrunkPlacer() {}
}
