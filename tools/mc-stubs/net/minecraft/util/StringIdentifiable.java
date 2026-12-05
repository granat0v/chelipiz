package net.minecraft.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Keyable;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface StringIdentifiable {
	public static final int CACHED_MAP_THRESHOLD = 0;
	String asString();
	static <E extends Enum<E> & StringIdentifiable>EnumCodec<E> createCodec(Supplier<E[]> enumValues) { throw new UnsupportedOperationException(); }
	static <E extends Enum<E> & StringIdentifiable>EnumCodec<E> createCodec(Supplier<E[]> enumValues, Function<String, String> valueNameTransformer) { throw new UnsupportedOperationException(); }
	static <T extends StringIdentifiable>Codec<T> createBasicCodec(Supplier<T[]> values) { throw new UnsupportedOperationException(); }
	static <T extends StringIdentifiable>Function<String, T> createMapper(T[] values) { throw new UnsupportedOperationException(); }
	static <T>Function<String, T> createMapper(T[] values, Function<T, String> valueNameTransformer) { throw new UnsupportedOperationException(); }
	static Keyable toKeyable(StringIdentifiable[] values) { throw new UnsupportedOperationException(); }
	class BasicCodec<S> implements Codec<S> {
		private Codec<S> codec;
		public BasicCodec(S[] values, Function<String, S> idToIdentifiable, ToIntFunction<S> identifiableToOrdinal) { throw new UnsupportedOperationException(); }
		public <T>DataResult<com.mojang.datafixers.util.Pair<S, T>> decode(DynamicOps<T> ops, T input) { throw new UnsupportedOperationException(); }
		public <T>DataResult<T> encode(S value, DynamicOps<T> ops, T prefix) { throw new UnsupportedOperationException(); }
		public BasicCodec() {}
	}
	class EnumCodec<E> extends BasicCodec<E> {
		private Function<String, E> idToIdentifiable;
		public EnumCodec(E[] values, Function<String, E> idToIdentifiable) { throw new UnsupportedOperationException(); }
		public E byId(String id) { throw new UnsupportedOperationException(); }
		public E byId(String id, E fallback) { throw new UnsupportedOperationException(); }
		public E byId(String id, Supplier<? extends E> fallbackSupplier) { throw new UnsupportedOperationException(); }
		public EnumCodec() {}
	}
}
