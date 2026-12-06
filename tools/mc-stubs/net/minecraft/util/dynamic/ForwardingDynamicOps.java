package net.minecraft.util.dynamic;

import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.ListBuilder;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public abstract class ForwardingDynamicOps<T> implements DynamicOps<T> {
	protected DynamicOps<T> delegate;
	public ForwardingDynamicOps(DynamicOps<T> delegate) { throw new UnsupportedOperationException(); }
	public T empty() { throw new UnsupportedOperationException(); }
	public T emptyMap() { throw new UnsupportedOperationException(); }
	public T emptyList() { throw new UnsupportedOperationException(); }
	public <U>U convertTo(DynamicOps<U> outputOps, T input) { throw new UnsupportedOperationException(); }
	public DataResult<Number> getNumberValue(T input) { throw new UnsupportedOperationException(); }
	public T createNumeric(Number number) { throw new UnsupportedOperationException(); }
	public T createByte(byte b) { throw new UnsupportedOperationException(); }
	public T createShort(short s) { throw new UnsupportedOperationException(); }
	public T createInt(int i) { throw new UnsupportedOperationException(); }
	public T createLong(long l) { throw new UnsupportedOperationException(); }
	public T createFloat(float f) { throw new UnsupportedOperationException(); }
	public T createDouble(double d) { throw new UnsupportedOperationException(); }
	public DataResult<Boolean> getBooleanValue(T input) { throw new UnsupportedOperationException(); }
	public T createBoolean(boolean value) { throw new UnsupportedOperationException(); }
	public DataResult<String> getStringValue(T input) { throw new UnsupportedOperationException(); }
	public T createString(String string) { throw new UnsupportedOperationException(); }
	public DataResult<T> mergeToList(T list, T value) { throw new UnsupportedOperationException(); }
	public DataResult<T> mergeToList(T list, List<T> values) { throw new UnsupportedOperationException(); }
	public DataResult<T> mergeToMap(T map, T key, T value) { throw new UnsupportedOperationException(); }
	public DataResult<T> mergeToMap(T map, MapLike<T> values) { throw new UnsupportedOperationException(); }
	public DataResult<T> mergeToMap(T map, Map<T, T> values) { throw new UnsupportedOperationException(); }
	public DataResult<T> mergeToPrimitive(T prefix, T value) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<Pair<T, T>>> getMapValues(T input) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<BiConsumer<T, T>>> getMapEntries(T input) { throw new UnsupportedOperationException(); }
	public T createMap(Map<T, T> map) { throw new UnsupportedOperationException(); }
	public T createMap(Stream<Pair<T, T>> map) { throw new UnsupportedOperationException(); }
	public DataResult<MapLike<T>> getMap(T input) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<T>> getStream(T input) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<Consumer<T>>> getList(T input) { throw new UnsupportedOperationException(); }
	public T createList(Stream<T> stream) { throw new UnsupportedOperationException(); }
	public DataResult<ByteBuffer> getByteBuffer(T input) { throw new UnsupportedOperationException(); }
	public T createByteList(ByteBuffer buf) { throw new UnsupportedOperationException(); }
	public DataResult<IntStream> getIntStream(T input) { throw new UnsupportedOperationException(); }
	public T createIntList(IntStream stream) { throw new UnsupportedOperationException(); }
	public DataResult<LongStream> getLongStream(T input) { throw new UnsupportedOperationException(); }
	public T createLongList(LongStream stream) { throw new UnsupportedOperationException(); }
	public T remove(T input, String key) { throw new UnsupportedOperationException(); }
	public boolean compressMaps() { throw new UnsupportedOperationException(); }
	public ListBuilder<T> listBuilder() { throw new UnsupportedOperationException(); }
	public RecordBuilder<T> mapBuilder() { throw new UnsupportedOperationException(); }
	protected class ForwardingListBuilder implements ListBuilder<T> {
		private ListBuilder<T> delegate;
		public ForwardingListBuilder(ListBuilder<T> delegate) { throw new UnsupportedOperationException(); }
		public DynamicOps<T> ops() { throw new UnsupportedOperationException(); }
		public DataResult<T> build(T prefix) { throw new UnsupportedOperationException(); }
		public DataResult<T> build(DataResult<T> prefix) { throw new UnsupportedOperationException(); }
		public ListBuilder<T> add(T value) { throw new UnsupportedOperationException(); }
		public ListBuilder<T> add(DataResult<T> value) { throw new UnsupportedOperationException(); }
		public <E>ListBuilder<T> add(E value, Encoder<E> encoder) { throw new UnsupportedOperationException(); }
		public <E>ListBuilder<T> addAll(Iterable<E> values, Encoder<E> encoder) { throw new UnsupportedOperationException(); }
		public ListBuilder<T> withErrorsFrom(DataResult<?> result) { throw new UnsupportedOperationException(); }
		public ListBuilder<T> mapError(UnaryOperator<String> onError) { throw new UnsupportedOperationException(); }
		public ForwardingListBuilder() {}
	}
	protected class ForwardingRecordBuilder implements RecordBuilder<T> {
		private RecordBuilder<T> delegate;
		public ForwardingRecordBuilder(RecordBuilder<T> delegate) { throw new UnsupportedOperationException(); }
		public DynamicOps<T> ops() { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> add(T key, T value) { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> add(T key, DataResult<T> value) { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> add(DataResult<T> key, DataResult<T> value) { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> add(String key, T value) { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> add(String key, DataResult<T> value) { throw new UnsupportedOperationException(); }
		public <E>RecordBuilder<T> add(String key, E value, Encoder<E> encoder) { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> withErrorsFrom(DataResult<?> result) { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> setLifecycle(Lifecycle lifecycle) { throw new UnsupportedOperationException(); }
		public RecordBuilder<T> mapError(UnaryOperator<String> onError) { throw new UnsupportedOperationException(); }
		public DataResult<T> build(T prefix) { throw new UnsupportedOperationException(); }
		public DataResult<T> build(DataResult<T> prefix) { throw new UnsupportedOperationException(); }
		public ForwardingRecordBuilder() {}
	}
	public ForwardingDynamicOps() {}
}
