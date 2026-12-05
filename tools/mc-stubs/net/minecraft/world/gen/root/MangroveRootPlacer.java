package net.minecraft.world.gen.root;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;

public class MangroveRootPlacer extends RootPlacer {
	public static int MAX_ROOT_WIDTH;
	public static int MAX_ROOT_LENGTH;
	public static MapCodec<MangroveRootPlacer> CODEC;
	private MangroveRootPlacement mangroveRootPlacement;
	public MangroveRootPlacer(IntProvider trunkOffsetY, BlockStateProvider rootProvider, Optional<AboveRootPlacement> aboveRootPlacement, MangroveRootPlacement mangroveRootPlacement) { throw new UnsupportedOperationException(); }
	public boolean generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, BlockPos trunkPos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	private boolean canGrow(TestableWorld world, Random random, BlockPos pos, Direction direction, BlockPos origin, List<BlockPos> offshootPositions, int rootLength) { throw new UnsupportedOperationException(); }
	protected List<BlockPos> getOffshootPositions(BlockPos pos, Direction direction, Random random, BlockPos origin) { throw new UnsupportedOperationException(); }
	protected boolean canGrowThrough(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void placeRoots(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected RootPlacerType<?> getType() { throw new UnsupportedOperationException(); }
	public MangroveRootPlacer() {}
}
