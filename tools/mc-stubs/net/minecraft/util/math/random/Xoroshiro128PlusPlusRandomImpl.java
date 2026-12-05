package net.minecraft.util.math.random;

import com.mojang.serialization.Codec;
import net.minecraft.util.Util;
import java.util.stream.LongStream;

public class Xoroshiro128PlusPlusRandomImpl {
	public static Codec<Xoroshiro128PlusPlusRandomImpl> CODEC;
	private long seedLo;
	private long seedHi;
	public Xoroshiro128PlusPlusRandomImpl(RandomSeed.XoroshiroSeed seed) { throw new UnsupportedOperationException(); }
	public Xoroshiro128PlusPlusRandomImpl(long seedLo, long seedHi) { throw new UnsupportedOperationException(); }
	public long next() { throw new UnsupportedOperationException(); }
	public Xoroshiro128PlusPlusRandomImpl() {}
}
