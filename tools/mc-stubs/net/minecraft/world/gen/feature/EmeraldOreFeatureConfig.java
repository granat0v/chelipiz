package net.minecraft.world.gen.feature;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.structure.rule.BlockStateMatchRuleTest;
import java.util.List;

public class EmeraldOreFeatureConfig implements FeatureConfig {
	public static Codec<EmeraldOreFeatureConfig> CODEC;
	public List<OreFeatureConfig.Target> targets;
	public EmeraldOreFeatureConfig(BlockState target, BlockState state) { throw new UnsupportedOperationException(); }
	public EmeraldOreFeatureConfig(List<OreFeatureConfig.Target> targets) { throw new UnsupportedOperationException(); }
	public EmeraldOreFeatureConfig() {}
}
