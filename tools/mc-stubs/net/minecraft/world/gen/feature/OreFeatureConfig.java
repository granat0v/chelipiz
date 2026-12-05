package net.minecraft.world.gen.feature;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.structure.rule.RuleTest;
import java.util.List;

public class OreFeatureConfig implements FeatureConfig {
	public static Codec<OreFeatureConfig> CODEC;
	public List<OreFeatureConfig.Target> targets;
	public int size;
	public float discardOnAirChance;
	public OreFeatureConfig(List<OreFeatureConfig.Target> targets, int size, float discardOnAirChance) { throw new UnsupportedOperationException(); }
	public OreFeatureConfig(List<OreFeatureConfig.Target> targets, int size) { throw new UnsupportedOperationException(); }
	public OreFeatureConfig(RuleTest test, BlockState state, int size, float discardOnAirChance) { throw new UnsupportedOperationException(); }
	public OreFeatureConfig(RuleTest test, BlockState state, int size) { throw new UnsupportedOperationException(); }
	public static OreFeatureConfig.Target createTarget(RuleTest test, BlockState state) { throw new UnsupportedOperationException(); }
	public static class Target {
		public static Codec<OreFeatureConfig.Target> CODEC;
		public RuleTest target;
		public BlockState state;
		public Target(RuleTest target, BlockState state) { throw new UnsupportedOperationException(); }
		public Target() {}
	}
	public OreFeatureConfig() {}
}
