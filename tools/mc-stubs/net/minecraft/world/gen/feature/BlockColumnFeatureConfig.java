package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import java.util.List;

public record BlockColumnFeatureConfig(List<BlockColumnFeatureConfig.Layer> layers, Direction direction, BlockPredicate allowedPlacement, boolean prioritizeTip) implements FeatureConfig {
	public static Codec<BlockColumnFeatureConfig> CODEC;
	public static BlockColumnFeatureConfig.Layer createLayer(IntProvider height, BlockStateProvider state) { throw new UnsupportedOperationException(); }
	public static BlockColumnFeatureConfig create(IntProvider height, BlockStateProvider state) { throw new UnsupportedOperationException(); }
	public record Layer(IntProvider height, BlockStateProvider state) {
		public static Codec<BlockColumnFeatureConfig.Layer> CODEC;
	}
}
