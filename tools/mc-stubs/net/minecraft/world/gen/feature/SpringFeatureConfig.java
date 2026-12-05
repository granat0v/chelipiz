package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;

public class SpringFeatureConfig implements FeatureConfig {
	public static Codec<SpringFeatureConfig> CODEC;
	public FluidState state;
	public boolean requiresBlockBelow;
	public int rockCount;
	public int holeCount;
	public RegistryEntryList<Block> validBlocks;
	public SpringFeatureConfig(FluidState state, boolean requiresBlockBelow, int rockCount, int holeCount, RegistryEntryList<Block> validBlocks) { throw new UnsupportedOperationException(); }
	public SpringFeatureConfig() {}
}
