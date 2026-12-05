package net.minecraft.util.dynamic;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.function.Function;

public record Range<T>(T minInclusive, T maxInclusive) {
	public static Codec<Range<Integer>> CODEC;
	public static <T extends Comparable<T>>Codec<Range<T>> createCodec(Codec<T> elementCodec) { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>Codec<Range<T>> createRangedCodec(Codec<T> codec, T minInclusive, T maxInclusive) { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>DataResult<Range<T>> validate(T minInclusive, T maxInclusive) { throw new UnsupportedOperationException(); }
	public <S extends Comparable<S>>Range<S> map(Function<? super T, ? extends S> f) { throw new UnsupportedOperationException(); }
	public boolean contains(T value) { throw new UnsupportedOperationException(); }
	public boolean contains(Range<T> other) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
