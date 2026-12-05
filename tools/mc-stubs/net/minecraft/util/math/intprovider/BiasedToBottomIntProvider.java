package net.minecraft.util.math.intprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.random.Random;

public class BiasedToBottomIntProvider extends IntProvider {
	public static MapCodec<BiasedToBottomIntProvider> CODEC;
	private int min;
	private int max;
	public BiasedToBottomIntProvider(int min, int max) { throw new UnsupportedOperationException(); }
	public static BiasedToBottomIntProvider create(int min, int max) { throw new UnsupportedOperationException(); }
	public int get(Random random) { throw new UnsupportedOperationException(); }
	public int getMin() { throw new UnsupportedOperationException(); }
	public int getMax() { throw new UnsupportedOperationException(); }
	public IntProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public BiasedToBottomIntProvider() {}
}
