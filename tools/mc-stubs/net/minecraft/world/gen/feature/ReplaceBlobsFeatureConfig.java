package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.intprovider.IntProvider;

public class ReplaceBlobsFeatureConfig implements FeatureConfig {
	public static Codec<ReplaceBlobsFeatureConfig> CODEC;
	public BlockState target;
	public BlockState state;
	private IntProvider radius;
	public ReplaceBlobsFeatureConfig(BlockState target, BlockState state, IntProvider radius) { throw new UnsupportedOperationException(); }
	public IntProvider getRadius() { throw new UnsupportedOperationException(); }
	public ReplaceBlobsFeatureConfig() {}
}
