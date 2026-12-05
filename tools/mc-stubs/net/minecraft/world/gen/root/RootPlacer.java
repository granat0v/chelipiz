package net.minecraft.world.gen.root;

import com.mojang.datafixers.Products.P3;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import java.util.Optional;
import java.util.function.BiConsumer;

public abstract class RootPlacer {
	public static Codec<RootPlacer> TYPE_CODEC;
	protected IntProvider trunkOffsetY;
	protected BlockStateProvider rootProvider;
	protected Optional<AboveRootPlacement> aboveRootPlacement;
	protected static <P extends RootPlacer>P3<Mu<P>, IntProvider, BlockStateProvider, Optional<AboveRootPlacement>> createCodecParts(Instance<P> instance) { throw new UnsupportedOperationException(); }
	public RootPlacer(IntProvider trunkOffsetY, BlockStateProvider rootProvider, Optional<AboveRootPlacement> aboveRootPlacement) { throw new UnsupportedOperationException(); }
	protected abstract RootPlacerType<?> getType();
	public abstract boolean generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, BlockPos trunkPos, TreeFeatureConfig config);
	protected boolean canGrowThrough(TestableWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void placeRoots(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected BlockState applyWaterlogging(TestableWorld world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPos trunkOffset(BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public RootPlacer() {}
}
