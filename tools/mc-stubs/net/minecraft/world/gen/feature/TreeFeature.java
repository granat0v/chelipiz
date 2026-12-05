package net.minecraft.world.gen.feature;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.Properties;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.BitSetVoxelSet;
import net.minecraft.util.shape.VoxelSet;
import net.minecraft.world.ModifiableWorld;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.treedecorator.TreeDecorator;
import java.util.Iterator;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.BiConsumer;

public class TreeFeature extends Feature<TreeFeatureConfig> {
	private static int FORCE_STATE_AND_NOTIFY_ALL;
	private static int MAX_LEAF_DISTANCE;
	public TreeFeature(Codec<TreeFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public static boolean isVine(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isAirOrLeaves(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean canReplace(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static void setBlockStateWithoutUpdatingNeighbors(ModifiableWorld world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private boolean generate(StructureWorldAccess world, Random random, BlockPos pos, BiConsumer<BlockPos, BlockState> rootPlacer, BiConsumer<BlockPos, BlockState> trunkPlacer, FoliagePlacer.BlockPlacer foliagePlacer, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private int getTopPosition(TestableWorld world, int height, BlockPos pos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected void setBlockState(ModifiableWorld world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public final boolean generate(FeatureContext<TreeFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static VoxelSet placeLogsAndLeaves(WorldAccess world, BlockBox box, Set<BlockPos> trunkPositions, Set<BlockPos> decoratorPositions, Set<BlockPos> rootPositions) { throw new UnsupportedOperationException(); }
	public static List<BlockPos> getLeafLitterPositions(TreeDecorator.Generator decoratorGenerator) { throw new UnsupportedOperationException(); }
	public TreeFeature() {}
}
