package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class NetherForestVegetationFeatureConfig extends BlockPileFeatureConfig {
	public static Codec<NetherForestVegetationFeatureConfig> VEGETATION_CODEC;
	public int spreadWidth;
	public int spreadHeight;
	public NetherForestVegetationFeatureConfig(BlockStateProvider stateProvider, int spreadWidth, int spreadHeight) { throw new UnsupportedOperationException(); }
	public NetherForestVegetationFeatureConfig() {}
}
