package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class HugeMushroomFeatureConfig implements FeatureConfig {
	public static Codec<HugeMushroomFeatureConfig> CODEC;
	public BlockStateProvider capProvider;
	public BlockStateProvider stemProvider;
	public int foliageRadius;
	public HugeMushroomFeatureConfig(BlockStateProvider capProvider, BlockStateProvider stemProvider, int foliageRadius) { throw new UnsupportedOperationException(); }
	public HugeMushroomFeatureConfig() {}
}
