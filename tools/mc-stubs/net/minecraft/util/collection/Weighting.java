package net.minecraft.util.collection;

import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.Optional;
import java.util.function.ToIntFunction;

public class Weighting {
	public Weighting() { throw new UnsupportedOperationException(); }
	public static <T>int getWeightSum(List<T> pool, ToIntFunction<T> weightGetter) { throw new UnsupportedOperationException(); }
	public static <T>Optional<T> getRandom(Random random, List<T> pool, int totalWeight, ToIntFunction<T> weightGetter) { throw new UnsupportedOperationException(); }
	public static <T>Optional<T> getAt(List<T> pool, int totalWeight, ToIntFunction<T> weightGetter) { throw new UnsupportedOperationException(); }
	public static <T>Optional<T> getRandom(Random random, List<T> pool, ToIntFunction<T> weightGetter) { throw new UnsupportedOperationException(); }
}
