package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.intprovider.IntProvider;

public class DeltaFeatureConfig implements FeatureConfig {
	public static Codec<DeltaFeatureConfig> CODEC;
	private BlockState contents;
	private BlockState rim;
	private IntProvider size;
	private IntProvider rimSize;
	public DeltaFeatureConfig(BlockState contents, BlockState rim, IntProvider size, IntProvider rimSize) { throw new UnsupportedOperationException(); }
	public BlockState getContents() { throw new UnsupportedOperationException(); }
	public BlockState getRim() { throw new UnsupportedOperationException(); }
	public IntProvider getSize() { throw new UnsupportedOperationException(); }
	public IntProvider getRimSize() { throw new UnsupportedOperationException(); }
	public DeltaFeatureConfig() {}
}
