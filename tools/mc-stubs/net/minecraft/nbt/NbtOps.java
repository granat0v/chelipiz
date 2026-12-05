package net.minecraft.nbt;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import com.mojang.serialization.RecordBuilder.AbstractStringBuilder;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class NbtOps implements DynamicOps<NbtElement> {
	public static NbtOps INSTANCE;
	public NbtOps() { throw new UnsupportedOperationException(); }
	public NbtElement empty() { throw new UnsupportedOperationException(); }
	public NbtElement emptyList() { throw new UnsupportedOperationException(); }
	public NbtElement emptyMap() { throw new UnsupportedOperationException(); }
	public <U>U convertTo(DynamicOps<U> dynamicOps, NbtElement element) { throw new UnsupportedOperationException(); }
	public DataResult<Number> getNumberValue(NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtElement createNumeric(Number number) { throw new UnsupportedOperationException(); }
	public NbtElement createByte(byte value) { throw new UnsupportedOperationException(); }
	public NbtElement createShort(short value) { throw new UnsupportedOperationException(); }
	public NbtElement createInt(int value) { throw new UnsupportedOperationException(); }
	public NbtElement createLong(long value) { throw new UnsupportedOperationException(); }
	public NbtElement createFloat(float value) { throw new UnsupportedOperationException(); }
	public NbtElement createDouble(double value) { throw new UnsupportedOperationException(); }
	public NbtElement createBoolean(boolean value) { throw new UnsupportedOperationException(); }
	public DataResult<String> getStringValue(NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtElement createString(String value) { throw new UnsupportedOperationException(); }
	public DataResult<NbtElement> mergeToList(NbtElement list, NbtElement element) { throw new UnsupportedOperationException(); }
	public DataResult<NbtElement> mergeToList(NbtElement list, List<NbtElement> elements) { throw new UnsupportedOperationException(); }
	public DataResult<NbtElement> mergeToMap(NbtElement map, NbtElement key, NbtElement value) { throw new UnsupportedOperationException(); }
	public DataResult<NbtElement> mergeToMap(NbtElement map, MapLike<NbtElement> entries) { throw new UnsupportedOperationException(); }
	public DataResult<NbtElement> mergeToMap(NbtElement map, Map<NbtElement, NbtElement> entries) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<Pair<NbtElement, NbtElement>>> getMapValues(NbtElement element) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<BiConsumer<NbtElement, NbtElement>>> getMapEntries(NbtElement element) { throw new UnsupportedOperationException(); }
	public DataResult<MapLike<NbtElement>> getMap(NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtElement createMap(Stream<Pair<NbtElement, NbtElement>> stream) { throw new UnsupportedOperationException(); }
	public DataResult<Stream<NbtElement>> getStream(NbtElement element) { throw new UnsupportedOperationException(); }
	public DataResult<Consumer<Consumer<NbtElement>>> getList(NbtElement element) { throw new UnsupportedOperationException(); }
	public DataResult<ByteBuffer> getByteBuffer(NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtElement createByteList(ByteBuffer byteBuffer) { throw new UnsupportedOperationException(); }
	public DataResult<IntStream> getIntStream(NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtElement createIntList(IntStream intStream) { throw new UnsupportedOperationException(); }
	public DataResult<LongStream> getLongStream(NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtElement createLongList(LongStream longStream) { throw new UnsupportedOperationException(); }
	public NbtElement createList(Stream<NbtElement> stream) { throw new UnsupportedOperationException(); }
	public NbtElement remove(NbtElement element, String key) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public RecordBuilder<NbtElement> mapBuilder() { throw new UnsupportedOperationException(); }
	private static Optional<NbtOps.Merger> createMerger(NbtElement nbt) { throw new UnsupportedOperationException(); }
	static class ByteArrayMerger implements NbtOps.Merger {
		private ByteArrayList list;
		public ByteArrayMerger(byte[] values) { throw new UnsupportedOperationException(); }
		public NbtOps.Merger merge(NbtElement nbt) { throw new UnsupportedOperationException(); }
		public NbtElement getResult() { throw new UnsupportedOperationException(); }
		public ByteArrayMerger() {}
	}
	static class CompoundListMerger implements NbtOps.Merger {
		private NbtList list;
		public CompoundListMerger() { throw new UnsupportedOperationException(); }
		public CompoundListMerger(NbtList nbtList) { throw new UnsupportedOperationException(); }
		public CompoundListMerger(IntArrayList source) { throw new UnsupportedOperationException(); }
		public CompoundListMerger(ByteArrayList source) { throw new UnsupportedOperationException(); }
		public CompoundListMerger(LongArrayList source) { throw new UnsupportedOperationException(); }
		public NbtOps.Merger merge(NbtElement nbt) { throw new UnsupportedOperationException(); }
		public NbtElement getResult() { throw new UnsupportedOperationException(); }
	}
	static class IntArrayMerger implements NbtOps.Merger {
		private IntArrayList list;
		public IntArrayMerger(int[] values) { throw new UnsupportedOperationException(); }
		public NbtOps.Merger merge(NbtElement nbt) { throw new UnsupportedOperationException(); }
		public NbtElement getResult() { throw new UnsupportedOperationException(); }
		public IntArrayMerger() {}
	}
	static class LongArrayMerger implements NbtOps.Merger {
		private LongArrayList list;
		public LongArrayMerger(long[] values) { throw new UnsupportedOperationException(); }
		public NbtOps.Merger merge(NbtElement nbt) { throw new UnsupportedOperationException(); }
		public NbtElement getResult() { throw new UnsupportedOperationException(); }
		public LongArrayMerger() {}
	}
	class MapBuilder extends AbstractStringBuilder<NbtElement, NbtCompound> {
		public MapBuilder() { throw new UnsupportedOperationException(); }
		protected NbtCompound initBuilder() { throw new UnsupportedOperationException(); }
		protected NbtCompound append(String key, NbtElement value, NbtCompound compound) { throw new UnsupportedOperationException(); }
		protected DataResult<NbtElement> build(NbtCompound accumulated, NbtElement prefix) { throw new UnsupportedOperationException(); }
	}
	interface Merger {
		NbtOps.Merger merge(NbtElement nbt);
		default NbtOps.Merger merge(Iterable<NbtElement> nbts) { throw new UnsupportedOperationException(); }
		default NbtOps.Merger merge(Stream<NbtElement> nbts) { throw new UnsupportedOperationException(); }
		NbtElement getResult();
	}
}
