package net.minecraft.storage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult.Error;
import com.mojang.serialization.DataResult.Success;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.ErrorReporter;
import org.jspecify.annotations.Nullable;

public class NbtWriteView implements WriteView {
	private ErrorReporter reporter;
	private DynamicOps<NbtElement> ops;
	private NbtCompound nbt;
	public NbtWriteView(ErrorReporter reporter, DynamicOps<NbtElement> ops, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static NbtWriteView create(ErrorReporter reporter, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static NbtWriteView create(ErrorReporter reporter) { throw new UnsupportedOperationException(); }
	public <T>void put(String key, Codec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public <T>void putNullable(String key, Codec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public <T>void put(MapCodec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public void putBoolean(String key, boolean value) { throw new UnsupportedOperationException(); }
	public void putByte(String key, byte value) { throw new UnsupportedOperationException(); }
	public void putShort(String key, short value) { throw new UnsupportedOperationException(); }
	public void putInt(String key, int value) { throw new UnsupportedOperationException(); }
	public void putLong(String key, long value) { throw new UnsupportedOperationException(); }
	public void putFloat(String key, float value) { throw new UnsupportedOperationException(); }
	public void putDouble(String key, double value) { throw new UnsupportedOperationException(); }
	public void putString(String key, String value) { throw new UnsupportedOperationException(); }
	public void putIntArray(String key, int[] value) { throw new UnsupportedOperationException(); }
	private ErrorReporter makeChildReporter(String key) { throw new UnsupportedOperationException(); }
	public WriteView get(String key) { throw new UnsupportedOperationException(); }
	public WriteView.ListView getList(String key) { throw new UnsupportedOperationException(); }
	public <T>WriteView.ListAppender<T> getListAppender(String key, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public void remove(String key) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public NbtCompound getNbt() { throw new UnsupportedOperationException(); }
	static class NbtListAppender<T> implements WriteView.ListAppender<T> {
		private ErrorReporter reporter;
		private String key;
		private DynamicOps<NbtElement> ops;
		private Codec<T> codec;
		private NbtList list;
		public NbtListAppender(ErrorReporter reporter, String key, DynamicOps<NbtElement> ops, Codec<T> codec, NbtList list) { throw new UnsupportedOperationException(); }
		public void add(T value) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public NbtListAppender() {}
	}
	static class NbtListView implements WriteView.ListView {
		private String key;
		private ErrorReporter reporter;
		private DynamicOps<NbtElement> ops;
		private NbtList list;
		public NbtListView(String key, ErrorReporter reporter, DynamicOps<NbtElement> ops, NbtList list) { throw new UnsupportedOperationException(); }
		public WriteView add() { throw new UnsupportedOperationException(); }
		public void removeLast() { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public NbtListView() {}
	}
	public record AppendToListError(String name, Object value, Error<?> error) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record EncodeFieldError(String name, Object value, Error<?> error) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public record MergeError(Object value, Error<?> error) implements ErrorReporter.Error {
		public String getMessage() { throw new UnsupportedOperationException(); }
	}
	public NbtWriteView() {}
}
