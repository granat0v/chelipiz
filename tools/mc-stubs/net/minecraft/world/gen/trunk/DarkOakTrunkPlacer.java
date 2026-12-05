package net.minecraft.world.gen.trunk;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import java.util.List;
import java.util.function.BiConsumer;

public class DarkOakTrunkPlacer extends TrunkPlacer {
	public static MapCodec<DarkOakTrunkPlacer> CODEC;
	public DarkOakTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) { throw new UnsupportedOperationException(); }
	protected TrunkPlacerType<?> getType() { throw new UnsupportedOperationException(); }
	public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	public DarkOakTrunkPlacer() {}
}
