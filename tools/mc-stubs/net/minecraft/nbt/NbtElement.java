package net.minecraft.nbt;

import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.nbt.visitor.NbtElementVisitor;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Optional;

public interface NbtElement {
	public static final int STRING_SIZE_BYTES = 0;
	public static final int LIST_SIZE_BYTES = 0;
	public static final int NUMBER_SIZE_BYTES = 0;
	public static final int COMPOUND_SIZE_BYTES = 0;
	public static final byte END_TYPE = (byte) 0;
	public static final byte BYTE_TYPE = (byte) 0;
	public static final byte SHORT_TYPE = (byte) 0;
	public static final byte INT_TYPE = (byte) 0;
	public static final byte LONG_TYPE = (byte) 0;
	public static final byte FLOAT_TYPE = (byte) 0;
	public static final byte DOUBLE_TYPE = (byte) 0;
	public static final byte BYTE_ARRAY_TYPE = (byte) 0;
	public static final byte STRING_TYPE = (byte) 0;
	public static final byte LIST_TYPE = (byte) 0;
	public static final byte COMPOUND_TYPE = (byte) 0;
	public static final byte INT_ARRAY_TYPE = (byte) 0;
	public static final byte LONG_ARRAY_TYPE = (byte) 0;
	public static final int MAX_DEPTH = 0;
	void write(DataOutput output) throws IOException;
	String toString();
	byte getType();
	NbtType<?> getNbtType();
	NbtElement copy();
	int getSizeInBytes();
	void accept(NbtElementVisitor visitor);
	NbtScanner.Result doAccept(NbtScanner visitor);
	default void accept(NbtScanner visitor) { throw new UnsupportedOperationException(); }
	default Optional<String> asString() { throw new UnsupportedOperationException(); }
	default Optional<Number> asNumber() { throw new UnsupportedOperationException(); }
	default Optional<Byte> asByte() { throw new UnsupportedOperationException(); }
	default Optional<Short> asShort() { throw new UnsupportedOperationException(); }
	default Optional<Integer> asInt() { throw new UnsupportedOperationException(); }
	default Optional<Long> asLong() { throw new UnsupportedOperationException(); }
	default Optional<Float> asFloat() { throw new UnsupportedOperationException(); }
	default Optional<Double> asDouble() { throw new UnsupportedOperationException(); }
	default Optional<Boolean> asBoolean() { throw new UnsupportedOperationException(); }
	default Optional<byte[]> asByteArray() { throw new UnsupportedOperationException(); }
	default Optional<int[]> asIntArray() { throw new UnsupportedOperationException(); }
	default Optional<long[]> asLongArray() { throw new UnsupportedOperationException(); }
	default Optional<NbtCompound> asCompound() { throw new UnsupportedOperationException(); }
	default Optional<NbtList> asNbtList() { throw new UnsupportedOperationException(); }
}
