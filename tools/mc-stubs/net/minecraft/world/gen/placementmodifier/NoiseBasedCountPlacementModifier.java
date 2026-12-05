package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;

public class NoiseBasedCountPlacementModifier extends AbstractCountPlacementModifier {
	public static MapCodec<NoiseBasedCountPlacementModifier> MODIFIER_CODEC;
	private int noiseToCountRatio;
	private double noiseFactor;
	private double noiseOffset;
	public NoiseBasedCountPlacementModifier(int noiseToCountRatio, double noiseFactor, double noiseOffset) { throw new UnsupportedOperationException(); }
	public static NoiseBasedCountPlacementModifier of(int noiseToCountRatio, double noiseFactor, double noiseOffset) { throw new UnsupportedOperationException(); }
	protected int getCount(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public NoiseBasedCountPlacementModifier() {}
}
