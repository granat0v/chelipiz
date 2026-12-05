package net.minecraft.world.gen.trunk;

import com.mojang.datafixers.Products.P3;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public abstract class TrunkPlacer {
	public static Codec<TrunkPlacer> TYPE_CODEC;
	private static int MAX_BASE_HEIGHT;
	private static int MAX_RANDOM_HEIGHT;
	public static int MAX_HEIGHT;
	protected int baseHeight;
	protected int firstRandomHeight;
	protected int secondRandomHeight;
	protected static <P extends TrunkPlacer>P3<Mu<P>, Integer, Integer, Integer> fillTrunkPlacerFields(Instance<P> instance) { throw new UnsupportedOperationException(); }
	public TrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) { throw new UnsupportedOperationException(); }
	protected abstract TrunkPlacerType<?> getType();
	public abstract List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config);
	public int getHeight(Random random) { throw new UnsupportedOperationException(); }
	private static boolean canGenerate(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected static void setToDirt(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected boolean getAndSetState(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected boolean getAndSetState(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config, Function<BlockState, BlockState> function) { throw new UnsupportedOperationException(); }
	protected void trySetState(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos.Mutable pos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean canReplaceOrIsLog(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public TrunkPlacer() {}
}
