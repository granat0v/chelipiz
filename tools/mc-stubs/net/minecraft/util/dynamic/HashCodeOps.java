package net.minecraft.util.dynamic;

import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hasher;
import com.google.common.hash.Hashing;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.ListBuilder;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.RecordBuilder.AbstractUniversalBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class HashCodeOps implements DynamicOps<HashCode> {
	private static byte TAG_EMPTY;
	private static byte TAG_MAP_START;
	private static byte TAG_MAP_END;
	private static byte TAG_LIST_START;
	private static byte TAG_LIST_END;
	private static byte TAG_BYTE;
	private static byte TAG_SHORT;
	private static byte TAG_INT;
	private static byte TAG_LONG;
	private static byte TAG_FLOAT;
	private static byte TAG_DOUBLE;
	private static byte TAG_STRING;
	private static byte TAG_BOOL;
	private static byte TAG_BYTE_LIST_START;
	private static byte TAG_BYTE_LIST_END;
	private static byte TAG_INT_LIST_START;
	private static byte TAG_INT_LIST_END;
	private static byte TAG_LONG_LIST_START;
	private static byte TAG_LONG_LIST_END;
	private static byte[] EMPTY_BYTES;
	private static byte[] FALSE_BYTES;
	private static byte[] TRUE_BYTES;
	public static byte[] emptyMapByteArray;
	public static byte[] emptyListByteArray;
	private static DataResult<Object> ERROR;
	private static Comparator<HashCode> HASH_CODE_COMPARATOR;
	private static Comparator<Entry<HashCode, HashCode>> ENTRY_COMPARATOR;
	private static Comparator<Pair<HashCode, HashCode>> PAIR_COMPARATOR;
	public static HashCodeOps INSTANCE;
	public HashFunction function;
	public HashCode empty;
	private HashCode emptyMap;
	private HashCode emptyList;
	private HashCode hashTrue;
	private HashCode hashFalse;
	public HashCodeOps(HashFunction function) { throw new UnsupportedOperationException(); }
	public HashCode empty() { throw new UnsupportedOperationException(); }
	public HashCode emptyMap() { throw new UnsupportedOperationException(); }
	public HashCode emptyList() { throw new UnsupportedOperationException(); }
	public HashCode createNumeric(Number number) { throw new UnsupportedOperationException(); }
	public HashCode createByte(byte b) { throw new UnsupportedOperationException(); }
	public HashCode createShort(short s) { throw new UnsupportedOperationException(); }
	public HashCode createInt(int i) { throw new UnsupportedOperationException(); }
	public HashCode createLong(long l) { throw new UnsupportedOperationException(); }
	public HashCode createFloat(float f) { throw new UnsupportedOperationException(); }
	public HashCode createDouble(double d) { throw new UnsupportedOperationException(); }
	public HashCode createString(String string) { throw new UnsupportedOperationException(); }
	public HashCode createBoolean(boolean value) { throw new UnsupportedOperationException(); }
	public HashCode createMap(Stream<Pair<HashCode, HashCode>> stream) { throw new UnsupportedOperationException(); }
	public HashCode createMap(Map<HashCode, HashCode> map) { throw new UnsupportedOperationException(); }
	public HashCode createList(Stream<HashCode> stream) { throw new UnsupportedOperationException(); }
	public HashCode createByteList(ByteBuffer byteBuffer) { throw new UnsupportedOperationException(); }
	public HashCode createIntList(IntStream intStream) { throw new UnsupportedOperationException(); }
	public HashCode createLongList(LongStream longStream) { throw new UnsupportedOperationException(); }
	public HashCode remove(HashCode hashCode, String key) { throw new UnsupportedOperationException(); }
	public RecordBuilder<HashCode> mapBuilder() { throw new UnsupportedOperationException(); }
	public ListBuilder<HashCode> listBuilder() { throw new UnsupportedOperationException(); }
	public <U>U convertTo(DynamicOps<U> dynamicOps, HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<Number> getNumberValue(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public Number getNumberValue(HashCode hashCode, Number fallback) { throw new UnsupportedOperationException(); }
	public DataResult<Boolean> getBooleanValue(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<String> getStringValue(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<HashCode> get(HashCode hashCode, String key) { throw new UnsupportedOperationException(); }
	public DataResult<HashCode> getGeneric(HashCode hashCode, HashCode key) { throw new UnsupportedOperationException(); }
	public HashCode set(HashCode hashCode, String key, HashCode value) { throw new UnsupportedOperationException(); }
	public HashCode update(HashCode hashCode, String key, Function<HashCode, HashCode> updater) { throw new UnsupportedOperationException(); }
	public HashCode updateGeneric(HashCode hashCode, HashCode key, Function<HashCode, HashCode> updater) { throw new UnsupportedOperationException(); }
	public DataResult<HashCode> mergeToList(HashCode hashCode, HashCode value) { throw new UnsupportedOperationException(); }
	public DataResult<HashCode> mergeToList(HashCode hashCode, List<HashCode> list) { throw new UnsupportedOperationException(); }
	public DataResult<HashCode> mergeToMap(HashCode hashCode, HashCode key, HashCode value) { throw new UnsupportedOperationException(); }
	public DataResult<HashCode> mergeToMap(HashCode hashCode, Map<HashCode, HashCode> map) { throw new UnsupportedOperationException(); }
	public DataResult<HashCode> mergeToMap(HashCode hashCode, MapLike<HashCode> mapLike) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<Pair<HashCode, HashCode>>> getMapValues(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<BiConsumer<HashCode, HashCode>>> getMapEntries(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<HashCode>> getStream(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<Consumer<HashCode>>> getList(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<MapLike<HashCode>> getMap(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<ByteBuffer> getByteBuffer(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<IntStream> getIntStream(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public DataResult<LongStream> getLongStream(HashCode hashCode) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	boolean isEmpty(HashCode hashCode) { throw new UnsupportedOperationException(); }
	private static Hasher hash(Hasher hasher, Map<HashCode, HashCode> map) { throw new UnsupportedOperationException(); }
	static Hasher hash(Hasher hasher, Stream<Pair<HashCode, HashCode>> pairs) { throw new UnsupportedOperationException(); }
	private static <T>DataResult<T> error() { throw new UnsupportedOperationException(); }
	final class Builder extends AbstractUniversalBuilder<HashCode, List<Pair<HashCode, HashCode>>> {
		public Builder() { throw new UnsupportedOperationException(); }
		protected List<Pair<HashCode, HashCode>> initBuilder() { throw new UnsupportedOperationException(); }
		protected List<Pair<HashCode, HashCode>> append(HashCode key, HashCode value, List<Pair<HashCode, HashCode>> list) { throw new UnsupportedOperationException(); }
		protected DataResult<HashCode> build(List<Pair<HashCode, HashCode>> list, HashCode prefix) { throw new UnsupportedOperationException(); }
	}
	class HashListBuilder extends AbstractListBuilder<HashCode, Hasher> {
		public HashListBuilder() { throw new UnsupportedOperationException(); }
		protected Hasher initBuilder() { throw new UnsupportedOperationException(); }
		protected Hasher add(Hasher hasher, HashCode hashCode) { throw new UnsupportedOperationException(); }
		protected DataResult<HashCode> build(Hasher hasher, HashCode prefix) { throw new UnsupportedOperationException(); }
	}
	public HashCodeOps() {}
}
