package net.minecraft.util.dynamic;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.ListBuilder;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.RecordBuilder.AbstractUniversalBuilder;
import net.minecraft.util.Unit;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class NullOps implements DynamicOps<Unit> {
	public static NullOps INSTANCE;
	private static MapLike<Unit> EMPTY_MAP;
	public NullOps() { throw new UnsupportedOperationException(); }
	public <U>U convertTo(DynamicOps<U> dynamicOps, Unit unit) { throw new UnsupportedOperationException(); }
	public Unit empty() { throw new UnsupportedOperationException(); }
	public Unit emptyMap() { throw new UnsupportedOperationException(); }
	public Unit emptyList() { throw new UnsupportedOperationException(); }
	public Unit createNumeric(Number number) { throw new UnsupportedOperationException(); }
	public Unit createByte(byte b) { throw new UnsupportedOperationException(); }
	public Unit createShort(short s) { throw new UnsupportedOperationException(); }
	public Unit createInt(int i) { throw new UnsupportedOperationException(); }
	public Unit createLong(long l) { throw new UnsupportedOperationException(); }
	public Unit createFloat(float f) { throw new UnsupportedOperationException(); }
	public Unit createDouble(double d) { throw new UnsupportedOperationException(); }
	public Unit createBoolean(boolean value) { throw new UnsupportedOperationException(); }
	public Unit createString(String string) { throw new UnsupportedOperationException(); }
	public DataResult<Number> getNumberValue(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<Boolean> getBooleanValue(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<String> getStringValue(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<Unit> mergeToList(Unit unit, Unit value) { throw new UnsupportedOperationException(); }
	public DataResult<Unit> mergeToList(Unit unit, List<Unit> list) { throw new UnsupportedOperationException(); }
	public DataResult<Unit> mergeToMap(Unit unit, Unit key, Unit value) { throw new UnsupportedOperationException(); }
	public DataResult<Unit> mergeToMap(Unit unit, Map<Unit, Unit> map) { throw new UnsupportedOperationException(); }
	public DataResult<Unit> mergeToMap(Unit unit, MapLike<Unit> mapLike) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<Pair<Unit, Unit>>> getMapValues(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<BiConsumer<Unit, Unit>>> getMapEntries(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<MapLike<Unit>> getMap(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<Unit>> getStream(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<Consumer<Unit>>> getList(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<ByteBuffer> getByteBuffer(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<IntStream> getIntStream(Unit unit) { throw new UnsupportedOperationException(); }
	public DataResult<LongStream> getLongStream(Unit unit) { throw new UnsupportedOperationException(); }
	public Unit createMap(Stream<Pair<Unit, Unit>> stream) { throw new UnsupportedOperationException(); }
	public Unit createMap(Map<Unit, Unit> map) { throw new UnsupportedOperationException(); }
	public Unit createList(Stream<Unit> stream) { throw new UnsupportedOperationException(); }
	public Unit createByteList(ByteBuffer byteBuffer) { throw new UnsupportedOperationException(); }
	public Unit createIntList(IntStream intStream) { throw new UnsupportedOperationException(); }
	public Unit createLongList(LongStream longStream) { throw new UnsupportedOperationException(); }
	public Unit remove(Unit unit, String key) { throw new UnsupportedOperationException(); }
	public RecordBuilder<Unit> mapBuilder() { throw new UnsupportedOperationException(); }
	public ListBuilder<Unit> listBuilder() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	static final class NullListBuilder extends AbstractListBuilder<Unit, Unit> {
		public NullListBuilder(DynamicOps<Unit> dynamicOps) { throw new UnsupportedOperationException(); }
		protected Unit initBuilder() { throw new UnsupportedOperationException(); }
		protected Unit add(Unit accumulator, Unit value) { throw new UnsupportedOperationException(); }
		protected DataResult<Unit> build(Unit accumulator, Unit prefix) { throw new UnsupportedOperationException(); }
		public NullListBuilder() {}
	}
	static final class NullMapBuilder extends AbstractUniversalBuilder<Unit, Unit> {
		public NullMapBuilder(DynamicOps<Unit> ops) { throw new UnsupportedOperationException(); }
		protected Unit initBuilder() { throw new UnsupportedOperationException(); }
		protected Unit append(Unit key, Unit value, Unit accumulator) { throw new UnsupportedOperationException(); }
		protected DataResult<Unit> build(Unit accumulator, Unit prefix) { throw new UnsupportedOperationException(); }
		public NullMapBuilder() {}
	}
}
