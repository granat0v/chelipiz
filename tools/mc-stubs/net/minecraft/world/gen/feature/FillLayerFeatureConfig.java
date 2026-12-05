package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.world.dimension.DimensionType;

public class FillLayerFeatureConfig implements FeatureConfig {
	public static Codec<FillLayerFeatureConfig> CODEC;
	public int height;
	public BlockState state;
	public FillLayerFeatureConfig(int height, BlockState state) { throw new UnsupportedOperationException(); }
	public FillLayerFeatureConfig() {}
}
