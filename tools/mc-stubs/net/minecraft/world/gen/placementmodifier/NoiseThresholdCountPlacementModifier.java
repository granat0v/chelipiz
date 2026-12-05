package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;

public class NoiseThresholdCountPlacementModifier extends AbstractCountPlacementModifier {
	private static double NOISE_SCALE;
	public static MapCodec<NoiseThresholdCountPlacementModifier> MODIFIER_CODEC;
	private double noiseLevel;
	private int belowNoise;
	private int aboveNoise;
	public NoiseThresholdCountPlacementModifier(double noiseLevel, int belowNoise, int aboveNoise) { throw new UnsupportedOperationException(); }
	public static NoiseThresholdCountPlacementModifier of(double noiseLevel, int belowNoise, int aboveNoise) { throw new UnsupportedOperationException(); }
	protected int getCount(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public NoiseThresholdCountPlacementModifier() {}
}
