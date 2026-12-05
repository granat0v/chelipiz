package net.minecraft.world.gen.heightprovider;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.HeightContext;

public class WeightedListHeightProvider extends HeightProvider {
	public static MapCodec<WeightedListHeightProvider> WEIGHTED_LIST_CODEC;
	private Pool<HeightProvider> weightedList;
	public WeightedListHeightProvider(Pool<HeightProvider> weightedList) { throw new UnsupportedOperationException(); }
	public int get(Random random, HeightContext context) { throw new UnsupportedOperationException(); }
	public HeightProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public WeightedListHeightProvider() {}
}
