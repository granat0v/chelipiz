package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;

public class SingleStateFeatureConfig implements FeatureConfig {
	public static Codec<SingleStateFeatureConfig> CODEC;
	public BlockState state;
	public SingleStateFeatureConfig(BlockState state) { throw new UnsupportedOperationException(); }
	public SingleStateFeatureConfig() {}
}
