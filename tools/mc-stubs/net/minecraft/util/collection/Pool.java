package net.minecraft.util.collection;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

public final class Pool<E> {
	private static int FLATTENED_CONTENT_THRESHOLD;
	private int totalWeight;
	private List<Weighted<E>> entries;
	private Content<E> content;
	public Pool(List<? extends Weighted<E>> entries) { throw new UnsupportedOperationException(); }
	public static <E>Pool<E> empty() { throw new UnsupportedOperationException(); }
	public static <E>Pool<E> of(E entry) { throw new UnsupportedOperationException(); }
	public static <E>Pool<E> of(Weighted<E>... entries) { throw new UnsupportedOperationException(); }
	public static <E>Pool<E> of(List<Weighted<E>> entries) { throw new UnsupportedOperationException(); }
	public static <E>Builder<E> builder() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public <T>Pool<T> transform(Function<E, T> function) { throw new UnsupportedOperationException(); }
	public Optional<E> getOrEmpty(Random random) { throw new UnsupportedOperationException(); }
	public E get(Random random) { throw new UnsupportedOperationException(); }
	public List<Weighted<E>> getEntries() { throw new UnsupportedOperationException(); }
	public static <E>Codec<Pool<E>> createCodec(Codec<E> entryCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<Pool<E>> createCodec(MapCodec<E> entryCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<Pool<E>> createNonEmptyCodec(Codec<E> entryCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<Pool<E>> createNonEmptyCodec(MapCodec<E> entryCodec) { throw new UnsupportedOperationException(); }
	public static <E, B extends ByteBuf>PacketCodec<B, Pool<E>> createPacketCodec(PacketCodec<B, E> entryCodec) { throw new UnsupportedOperationException(); }
	public boolean contains(E value) { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public static class Builder<E> {
		private ImmutableList.Builder<Weighted<E>> entries;
		public Builder<E> add(E object) { throw new UnsupportedOperationException(); }
		public Builder<E> add(E object, int weight) { throw new UnsupportedOperationException(); }
		public Pool<E> build() { throw new UnsupportedOperationException(); }
	}
	interface Content<E> {
		E get(int i);
	}
	static class FlattenedContent<E> implements Content<E> {
		private Object[] entries;
		public FlattenedContent(List<Weighted<E>> entries, int totalWeight) { throw new UnsupportedOperationException(); }
		public E get(int i) { throw new UnsupportedOperationException(); }
		public FlattenedContent() {}
	}
	static class WrappedContent<E> implements Content<E> {
		private Weighted<?>[] entries;
		public WrappedContent(List<Weighted<E>> entries) { throw new UnsupportedOperationException(); }
		public E get(int i) { throw new UnsupportedOperationException(); }
		public WrappedContent() {}
	}
	public Pool() {}
}
