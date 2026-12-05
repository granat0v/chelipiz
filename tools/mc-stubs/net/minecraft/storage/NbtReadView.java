package net.minecraft.storage;

import com.google.common.collect.AbstractIterator;
import com.google.common.collect.Streams;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult.Error;
import com.mojang.serialization.DataResult.Success;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import net.minecraft.nbt.*;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.ErrorReporter;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Stream;

public class NbtReadView implements ReadView {
	private ErrorReporter reporter;
	private ReadContext context;
	private NbtCompound nbt;
	public NbtReadView(ErrorReporter reporter, ReadContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static ReadView create(ErrorReporter reporter, RegistryWrapper.WrapperLookup registries, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static ReadView.ListReadView createList(ErrorReporter reporter, RegistryWrapper.WrapperLookup registries, List<NbtCompound> elements) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> read(String key, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> read(MapCodec<T> mapCodec) { throw new UnsupportedOperationException(); }
	private <T extends NbtElement>T get(String key, NbtType<T> expectedType) { throw new UnsupportedOperationException(); }
	private AbstractNbtNumber getNumber(String key) { throw new UnsupportedOperationException(); }
	public Optional<ReadView> getOptionalReadView(String key) { throw new UnsupportedOperationException(); }
	public ReadView getReadView(String key) { throw new UnsupportedOperationException(); }
	public Optional<ReadView.ListReadView> getOptionalListReadView(String key) { throw new UnsupportedOperationException(); }
	public ReadView.ListReadView getListReadView(String key) { throw new UnsupportedOperationException(); }
	public <T>Optional<ReadView.TypedListReadView<T>> getOptionalTypedListView(String key, Codec<T> typeCodec) { throw new UnsupportedOperationException(); }
	public <T>ReadView.TypedListReadView<T> getTypedListView(String key, Codec<T> typeCodec) { throw new UnsupportedOperationException(); }
	public boolean getBoolean(String key, boolean fallback) { throw new UnsupportedOperationException(); }
	public byte getByte(String key, byte fallback) { throw new UnsupportedOperationException(); }
	public int getShort(String key, short fallback) { throw new UnsupportedOperationException(); }
	public Optional<Integer> getOptionalInt(String key) { throw new UnsupportedOperationException(); }
	public int getInt(String key, int fallback) { throw new UnsupportedOperationException(); }
	public long getLong(String key, long fallback) { throw new UnsupportedOperationException(); }
	public Optional<Long> getOptionalLong(String key) { throw new UnsupportedOperationException(); }
	public float getFloat(String key, float fallback) { throw new UnsupportedOperationException(); }
	public double getDouble(String key, double fallback) { throw new UnsupportedOperationException(); }
	public Optional<String> getOptionalString(String key) { throw new UnsupportedOperationException(); }
	public String getString(String key, String fallback) { throw new UnsupportedOperationException(); }
	public Optional<int[]> getOptionalIntArray(String key) { throw new UnsupportedOperationException(); }
	public RegistryWrapper.WrapperLookup getRegistries() { throw new UnsupportedOperationException(); }
	private ReadView createChildReadView(String key, NbtCompound compound) { throw new UnsupportedOperationException(); }
	static ReadView createReadView(ErrorReporter reporter, ReadContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private ReadView.ListReadView createChildListReadView(String key, ReadContext ctx, NbtList list) { throw new UnsupportedOperationException(); }
	private <T>ReadView.TypedListReadView<T> createTypedListReadView(String key, NbtList list, Codec<T> typeCodec) { throw new UnsupportedOperationException(); }
	static class ChildListReadView implements ReadView.ListReadView {
		private ErrorReporter reporter;
		private String name;
		public ReadContext context;
		private NbtList list;
		public ChildListReadView(ErrorReporter reporter, String name, ReadContext context, NbtList list) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		ErrorReporter createErrorReporter(int index) { throw new UnsupportedOperationException(); }
		void reportExpectedTypeAtIndexError(int index, NbtElement element) { throw new UnsupportedOperationException(); }
		public Stream<ReadView> stream() { throw new UnsupportedOperationException(); }
		public Iterator<ReadView> iterator() { throw new UnsupportedOperationException(); }
		public ChildListReadView() {}
	}
	static class NbtListReadView implements ReadView.ListReadView {
		private ErrorReporter reporter;
		private ReadContext context;
		private List<NbtCompound> nbts;
		public NbtListReadView(ErrorReporter reporter, ReadContext context, List<NbtCompound> nbts) { throw new UnsupportedOperationException(); }
		ReadView createReadView(int index, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public Stream<ReadView> stream() { throw new UnsupportedOperationException(); }
		public Iterator<ReadView> iterator() { throw new UnsupportedOperationException(); }
		public NbtListReadView() {}
	}
	static class NbtTypedListReadView<T> implements ReadView.TypedListReadView<T> {
		private ErrorReporter reporter;
		private String name;
		public ReadContext context;
		public Codec<T> typeCodec;
		private NbtList list;
		public NbtTypedListReadView(ErrorReporter reporter, String name, ReadContext context, Codec<T> typeCodec, NbtList list) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		void reportDecodeAtIndexError(int index, NbtElement element, Error<?> error) { throw new UnsupportedOperationException(); }
		public Stream<T> stream() { throw new UnsupportedOperationException(); }
		public Iterator<T> iterator() { throw new UnsupportedOperationException(); }
		public NbtTypedListReadView() {}
	}
	public record DecodeAtIndexError(String name, int index, NbtElement element, Error<?> error) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record DecodeError(String name, NbtElement element, Error<?> error) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record DecodeMapError(Error<?> error) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record ExpectedNumberError(String name, NbtType<?> actual) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record ExpectedTypeAtIndexError(String name, int index, NbtType<?> expected, NbtType<?> actual) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record ExpectedTypeError(String name, NbtType<?> expected, NbtType<?> actual) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public NbtReadView() {}
}
