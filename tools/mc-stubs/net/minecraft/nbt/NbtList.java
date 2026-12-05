package net.minecraft.nbt;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.nbt.visitor.NbtElementVisitor;
import net.minecraft.nbt.visitor.StringNbtWriter;
import org.jspecify.annotations.Nullable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.*;
import java.util.stream.Stream;

public final class NbtList extends AbstractList<NbtElement> implements AbstractNbtList {
	private static String HOMOGENIZED_ENTRY_KEY;
	private static int SIZE;
	private static int BYTES_PER_ENTRY_HEADER;
	public static NbtType<NbtList> TYPE;
	private List<NbtElement> value;
	public NbtList() { throw new UnsupportedOperationException(); }
	public NbtList(List<NbtElement> value) { throw new UnsupportedOperationException(); }
	private static NbtElement unwrap(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static boolean isConvertedEntry(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static NbtElement wrapIfNeeded(byte type, NbtElement element) { throw new UnsupportedOperationException(); }
	private static NbtCompound convertToCompound(NbtElement nbt) { throw new UnsupportedOperationException(); }
	public void write(DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	byte getValueType() { throw new UnsupportedOperationException(); }
	public void unwrapAndAdd(NbtElement nbt) { throw new UnsupportedOperationException(); }
	public int getSizeInBytes() { throw new UnsupportedOperationException(); }
	public byte getType() { throw new UnsupportedOperationException(); }
	public NbtType<NbtList> getNbtType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public NbtElement get(int index) { throw new UnsupportedOperationException(); }
	public NbtElement remove(int index) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public Optional<NbtCompound> getCompound(int index) { throw new UnsupportedOperationException(); }
	public NbtCompound getCompoundOrEmpty(int index) { throw new UnsupportedOperationException(); }
	public Optional<NbtList> getList(int index) { throw new UnsupportedOperationException(); }
	public NbtList getListOrEmpty(int index) { throw new UnsupportedOperationException(); }
	public Optional<Short> getShort(int index) { throw new UnsupportedOperationException(); }
	public short getShort(int index, short fallback) { throw new UnsupportedOperationException(); }
	public Optional<Integer> getInt(int index) { throw new UnsupportedOperationException(); }
	public int getInt(int index, int fallback) { throw new UnsupportedOperationException(); }
	public Optional<int[]> getIntArray(int index) { throw new UnsupportedOperationException(); }
	public Optional<long[]> getLongArray(int index) { throw new UnsupportedOperationException(); }
	public Optional<Double> getDouble(int index) { throw new UnsupportedOperationException(); }
	public double getDouble(int index, double fallback) { throw new UnsupportedOperationException(); }
	public Optional<Float> getFloat(int index) { throw new UnsupportedOperationException(); }
	public float getFloat(int index, float fallback) { throw new UnsupportedOperationException(); }
	public Optional<String> getString(int index) { throw new UnsupportedOperationException(); }
	public String getString(int index, String fallback) { throw new UnsupportedOperationException(); }
	private NbtElement getNullable(int index) { throw new UnsupportedOperationException(); }
	private Optional<NbtElement> getOptional(int index) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public NbtElement set(int index, NbtElement element) { throw new UnsupportedOperationException(); }
	public void add(int index, NbtElement element) { throw new UnsupportedOperationException(); }
	public boolean setElement(int index, NbtElement element) { throw new UnsupportedOperationException(); }
	public boolean addElement(int index, NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtList copy() { throw new UnsupportedOperationException(); }
	public Optional<NbtList> asNbtList() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public Stream<NbtElement> stream() { throw new UnsupportedOperationException(); }
	public Stream<NbtCompound> streamCompounds() { throw new UnsupportedOperationException(); }
	public void accept(NbtElementVisitor visitor) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public NbtScanner.Result doAccept(NbtScanner visitor) { throw new UnsupportedOperationException(); }
}
