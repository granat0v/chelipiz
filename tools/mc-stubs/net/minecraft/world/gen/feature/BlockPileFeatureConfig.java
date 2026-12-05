package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class BlockPileFeatureConfig implements FeatureConfig {
	public static Codec<BlockPileFeatureConfig> CODEC;
	public BlockStateProvider stateProvider;
	public BlockPileFeatureConfig(BlockStateProvider stateProvider) { throw new UnsupportedOperationException(); }
	public BlockPileFeatureConfig() {}
}
