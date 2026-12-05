package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import net.minecraft.world.gen.treedecorator.TreeDecorator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class FallenTreeFeature extends Feature<FallenTreeFeatureConfig> {
	private static int MIN_LOG_OFFSET;
	private static int LOG_PLACEMENT_OFFSET;
	private static int MAX_GROUND_SEARCH_STEPS;
	private static int MAX_UNSUPPORTED_LOG_BLOCKS;
	private static int STUMP_OFFSET;
	public FallenTreeFeature(Codec<FallenTreeFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<FallenTreeFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void generate(FallenTreeFeatureConfig config, BlockPos pos, StructureWorldAccess world, Random random) { throw new UnsupportedOperationException(); }
	private void moveToGroundPos(StructureWorldAccess world, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	private void generateStump(FallenTreeFeatureConfig config, StructureWorldAccess world, Random random, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	private boolean canPlaceLog(StructureWorldAccess world, int length, BlockPos.Mutable pos, Direction direction) { throw new UnsupportedOperationException(); }
	private void generateLog(FallenTreeFeatureConfig config, StructureWorldAccess world, Random random, int length, BlockPos.Mutable pos, Direction direction) { throw new UnsupportedOperationException(); }
	private boolean canReplaceAndHasSolidBelow(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isSolidBelow(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private BlockPos setBlockStateAndGetPos(FallenTreeFeatureConfig config, StructureWorldAccess world, Random random, BlockPos.Mutable pos, Function<BlockState, BlockState> stateFunction) { throw new UnsupportedOperationException(); }
	private void applyDecorators(StructureWorldAccess world, Random random, Set<BlockPos> positions, List<TreeDecorator> decorators) { throw new UnsupportedOperationException(); }
	private BiConsumer<BlockPos, BlockState> createStatePlacer(StructureWorldAccess world) { throw new UnsupportedOperationException(); }
	private static Function<BlockState, BlockState> createAxisApplier(Direction direction) { throw new UnsupportedOperationException(); }
	public FallenTreeFeature() {}
}
