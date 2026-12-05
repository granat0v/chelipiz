package net.minecraft.util.math.random;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import java.util.Optional;

public class RandomSequence {
	public static Codec<RandomSequence> CODEC;
	private Xoroshiro128PlusPlusRandom source;
	public RandomSequence(Xoroshiro128PlusPlusRandom source) { throw new UnsupportedOperationException(); }
	public RandomSequence(long seed, Identifier id) { throw new UnsupportedOperationException(); }
	public RandomSequence(long seed, Optional<Identifier> id) { throw new UnsupportedOperationException(); }
	private static Xoroshiro128PlusPlusRandom createSource(long seed, Optional<Identifier> id) { throw new UnsupportedOperationException(); }
	public static RandomSeed.XoroshiroSeed createSeed(Identifier id) { throw new UnsupportedOperationException(); }
	public Random getSource() { throw new UnsupportedOperationException(); }
	public RandomSequence() {}
}
