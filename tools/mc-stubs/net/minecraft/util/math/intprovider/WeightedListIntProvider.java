package net.minecraft.util.math.intprovider;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.math.random.Random;

public class WeightedListIntProvider extends IntProvider {
	public static MapCodec<WeightedListIntProvider> CODEC;
	private Pool<IntProvider> weightedList;
	private int min;
	private int max;
	public WeightedListIntProvider(Pool<IntProvider> weightedList) { throw new UnsupportedOperationException(); }
	public int get(Random random) { throw new UnsupportedOperationException(); }
	public int getMin() { throw new UnsupportedOperationException(); }
	public int getMax() { throw new UnsupportedOperationException(); }
	public IntProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public WeightedListIntProvider() {}
}
