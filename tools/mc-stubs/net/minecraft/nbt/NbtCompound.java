package net.minecraft.nbt;

import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.*;
import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.nbt.visitor.NbtElementVisitor;
import net.minecraft.nbt.visitor.StringNbtWriter;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.BiConsumer;

public final class NbtCompound implements NbtElement {
	private static Logger LOGGER;
	private static int KEY_HEADER_BYTES;
	private static int BYTES_PER_KEY_CHAR;
	private static int ENTRY_OVERHEAD_BYTES;
	private static int SIZE;
	public static Codec<NbtCompound> CODEC;
	public static NbtType<NbtCompound> TYPE;
	private Map<String, NbtElement> entries;
	public NbtCompound(Map<String, NbtElement> entries) { throw new UnsupportedOperationException(); }
	public NbtCompound() { throw new UnsupportedOperationException(); }
	public void write(DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public int getSizeInBytes() { throw new UnsupportedOperationException(); }
	public Set<String> getKeys() { throw new UnsupportedOperationException(); }
	public Set<Entry<String, NbtElement>> entrySet() { throw new UnsupportedOperationException(); }
	public Collection<NbtElement> values() { throw new UnsupportedOperationException(); }
	public void forEach(BiConsumer<String, NbtElement> entryConsumer) { throw new UnsupportedOperationException(); }
	public byte getType() { throw new UnsupportedOperationException(); }
	public NbtType<NbtCompound> getNbtType() { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	public NbtElement put(String key, NbtElement element) { throw new UnsupportedOperationException(); }
	public void putByte(String key, byte value) { throw new UnsupportedOperationException(); }
	public void putShort(String key, short value) { throw new UnsupportedOperationException(); }
	public void putInt(String key, int value) { throw new UnsupportedOperationException(); }
	public void putLong(String key, long value) { throw new UnsupportedOperationException(); }
	public void putFloat(String key, float value) { throw new UnsupportedOperationException(); }
	public void putDouble(String key, double value) { throw new UnsupportedOperationException(); }
	public void putString(String key, String value) { throw new UnsupportedOperationException(); }
	public void putByteArray(String key, byte[] value) { throw new UnsupportedOperationException(); }
	public void putIntArray(String key, int[] value) { throw new UnsupportedOperationException(); }
	public void putLongArray(String key, long[] value) { throw new UnsupportedOperationException(); }
	public void putBoolean(String key, boolean value) { throw new UnsupportedOperationException(); }
	public NbtElement get(String key) { throw new UnsupportedOperationException(); }
	public boolean contains(String key) { throw new UnsupportedOperationException(); }
	private Optional<NbtElement> getOptional(String key) { throw new UnsupportedOperationException(); }
	public Optional<Byte> getByte(String key) { throw new UnsupportedOperationException(); }
	public byte getByte(String key, byte fallback) { throw new UnsupportedOperationException(); }
	public Optional<Short> getShort(String key) { throw new UnsupportedOperationException(); }
	public short getShort(String key, short fallback) { throw new UnsupportedOperationException(); }
	public Optional<Integer> getInt(String key) { throw new UnsupportedOperationException(); }
	public int getInt(String key, int fallback) { throw new UnsupportedOperationException(); }
	public Optional<Long> getLong(String key) { throw new UnsupportedOperationException(); }
	public long getLong(String key, long fallback) { throw new UnsupportedOperationException(); }
	public Optional<Float> getFloat(String key) { throw new UnsupportedOperationException(); }
	public float getFloat(String key, float fallback) { throw new UnsupportedOperationException(); }
	public Optional<Double> getDouble(String key) { throw new UnsupportedOperationException(); }
	public double getDouble(String key, double fallback) { throw new UnsupportedOperationException(); }
	public Optional<String> getString(String key) { throw new UnsupportedOperationException(); }
	public String getString(String key, String fallback) { throw new UnsupportedOperationException(); }
	public Optional<byte[]> getByteArray(String key) { throw new UnsupportedOperationException(); }
	public Optional<int[]> getIntArray(String key) { throw new UnsupportedOperationException(); }
	public Optional<long[]> getLongArray(String key) { throw new UnsupportedOperationException(); }
	public Optional<NbtCompound> getCompound(String key) { throw new UnsupportedOperationException(); }
	public NbtCompound getCompoundOrEmpty(String key) { throw new UnsupportedOperationException(); }
	public Optional<NbtList> getList(String key) { throw new UnsupportedOperationException(); }
	public NbtList getListOrEmpty(String key) { throw new UnsupportedOperationException(); }
	public Optional<Boolean> getBoolean(String key) { throw new UnsupportedOperationException(); }
	public boolean getBoolean(String key, boolean fallback) { throw new UnsupportedOperationException(); }
	public NbtElement remove(String key) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	protected NbtCompound shallowCopy() { throw new UnsupportedOperationException(); }
	public NbtCompound copy() { throw new UnsupportedOperationException(); }
	public Optional<NbtCompound> asCompound() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	private static void write(String key, NbtElement element, DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	static NbtElement read(NbtType<?> reader, String key, DataInput input, NbtSizeTracker tracker) { throw new UnsupportedOperationException(); }
	public NbtCompound copyFrom(NbtCompound source) { throw new UnsupportedOperationException(); }
	public void accept(NbtElementVisitor visitor) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result doAccept(NbtScanner visitor) { throw new UnsupportedOperationException(); }
	public <T>void put(String key, Codec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public <T>void put(String key, Codec<T> codec, DynamicOps<NbtElement> ops, T value) { throw new UnsupportedOperationException(); }
	public <T>void putNullable(String key, Codec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public <T>void putNullable(String key, Codec<T> codec, DynamicOps<NbtElement> ops, T value) { throw new UnsupportedOperationException(); }
	public <T>void copyFromCodec(MapCodec<T> codec, T value) { throw new UnsupportedOperationException(); }
	public <T>void copyFromCodec(MapCodec<T> codec, DynamicOps<NbtElement> ops, T value) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> get(String key, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> get(String key, Codec<T> codec, DynamicOps<NbtElement> ops) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> decode(MapCodec<T> codec) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> decode(MapCodec<T> codec, DynamicOps<NbtElement> ops) { throw new UnsupportedOperationException(); }
}
