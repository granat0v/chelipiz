package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class GeodeCrackConfig {
	public static Codec<GeodeCrackConfig> CODEC;
	public double generateCrackChance;
	public double baseCrackSize;
	public int crackPointOffset;
	public GeodeCrackConfig(double generateCrackChance, double baseCrackSize, int crackPointOffset) { throw new UnsupportedOperationException(); }
	public GeodeCrackConfig() {}
}
