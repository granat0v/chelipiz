package net.minecraft.util.collection;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.util.math.random.Random;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

public class WeightedList<U> implements Iterable<U> {
	protected List<Entry<U>> entries;
	private Random random;
	public WeightedList() { throw new UnsupportedOperationException(); }
	public WeightedList(List<Entry<U>> list) { throw new UnsupportedOperationException(); }
	public static <U>Codec<WeightedList<U>> createCodec(Codec<U> codec) { throw new UnsupportedOperationException(); }
	public WeightedList<U> add(U data, int weight) { throw new UnsupportedOperationException(); }
	public WeightedList<U> shuffle() { throw new UnsupportedOperationException(); }
	public Stream<U> stream() { throw new UnsupportedOperationException(); }
	public Iterator<U> iterator() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static class Entry<T> {
		public T data;
		public int weight;
		private double shuffledOrder;
		public Entry(T data, int weight) { throw new UnsupportedOperationException(); }
		private double getShuffledOrder() { throw new UnsupportedOperationException(); }
		void setShuffledOrder(float randomValue) { throw new UnsupportedOperationException(); }
		public T getElement() { throw new UnsupportedOperationException(); }
		public int getWeight() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public static <E>Codec<Entry<E>> createCodec(Codec<E> codec) { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
}
