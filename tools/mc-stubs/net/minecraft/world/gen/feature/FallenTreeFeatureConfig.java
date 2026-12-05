package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.treedecorator.TreeDecorator;
import java.util.ArrayList;
import java.util.List;

public class FallenTreeFeatureConfig implements FeatureConfig {
	public static Codec<FallenTreeFeatureConfig> CODEC;
	public BlockStateProvider trunkProvider;
	public IntProvider logLength;
	public List<TreeDecorator> stumpDecorators;
	public List<TreeDecorator> logDecorators;
	public FallenTreeFeatureConfig(BlockStateProvider trunkProvider, IntProvider logLength, List<TreeDecorator> stumpDecorators, List<TreeDecorator> logDecorators) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private BlockStateProvider trunkProvider;
		private IntProvider logLength;
		private List<TreeDecorator> stumpDecorators;
		private List<TreeDecorator> logDecorators;
		public Builder(BlockStateProvider trunkProvider, IntProvider logLength) { throw new UnsupportedOperationException(); }
		public FallenTreeFeatureConfig.Builder stumpDecorators(List<TreeDecorator> stumpDecorators) { throw new UnsupportedOperationException(); }
		public FallenTreeFeatureConfig.Builder logDecorators(List<TreeDecorator> logDecorators) { throw new UnsupportedOperationException(); }
		public FallenTreeFeatureConfig build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public FallenTreeFeatureConfig() {}
}
