package net.minecraft.world.gen.feature;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Blocks;
import net.minecraft.world.gen.feature.size.FeatureSize;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.root.RootPlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.treedecorator.TreeDecorator;
import net.minecraft.world.gen.trunk.TrunkPlacer;
import java.util.List;
import java.util.Optional;

public class TreeFeatureConfig implements FeatureConfig {
	public static Codec<TreeFeatureConfig> CODEC;
	public BlockStateProvider trunkProvider;
	public BlockStateProvider dirtProvider;
	public TrunkPlacer trunkPlacer;
	public BlockStateProvider foliageProvider;
	public FoliagePlacer foliagePlacer;
	public Optional<RootPlacer> rootPlacer;
	public FeatureSize minimumSize;
	public List<TreeDecorator> decorators;
	public boolean ignoreVines;
	public boolean forceDirt;
	public TreeFeatureConfig(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, Optional<RootPlacer> rootPlacer, BlockStateProvider dirtProvider, FeatureSize minimumSize, List<TreeDecorator> decorators, boolean ignoreVines, boolean forceDirt) { throw new UnsupportedOperationException(); }
	public static class Builder {
		public BlockStateProvider trunkProvider;
		private TrunkPlacer trunkPlacer;
		public BlockStateProvider foliageProvider;
		private FoliagePlacer foliagePlacer;
		private Optional<RootPlacer> rootPlacer;
		private BlockStateProvider dirtProvider;
		private FeatureSize minimumSize;
		private List<TreeDecorator> decorators;
		private boolean ignoreVines;
		private boolean forceDirt;
		public Builder(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, Optional<RootPlacer> rootPlacer, FeatureSize minimumSize) { throw new UnsupportedOperationException(); }
		public Builder(BlockStateProvider trunkProvider, TrunkPlacer trunkPlacer, BlockStateProvider foliageProvider, FoliagePlacer foliagePlacer, FeatureSize minimumSize) { throw new UnsupportedOperationException(); }
		public TreeFeatureConfig.Builder dirtProvider(BlockStateProvider dirtProvider) { throw new UnsupportedOperationException(); }
		public TreeFeatureConfig.Builder decorators(List<TreeDecorator> decorators) { throw new UnsupportedOperationException(); }
		public TreeFeatureConfig.Builder ignoreVines() { throw new UnsupportedOperationException(); }
		public TreeFeatureConfig.Builder forceDirt() { throw new UnsupportedOperationException(); }
		public TreeFeatureConfig build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public TreeFeatureConfig() {}
}
