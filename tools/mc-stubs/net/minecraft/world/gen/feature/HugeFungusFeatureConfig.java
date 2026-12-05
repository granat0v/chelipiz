package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;

public class HugeFungusFeatureConfig implements FeatureConfig {
	public static Codec<HugeFungusFeatureConfig> CODEC;
	public BlockState validBaseBlock;
	public BlockState stemState;
	public BlockState hatState;
	public BlockState decorationState;
	public BlockPredicate replaceableBlocks;
	public boolean planted;
	public HugeFungusFeatureConfig(BlockState validBaseBlock, BlockState stemState, BlockState hatState, BlockState decorationState, BlockPredicate replaceableBlocks, boolean planted) { throw new UnsupportedOperationException(); }
	public HugeFungusFeatureConfig() {}
}
