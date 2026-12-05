package net.minecraft.nbt.scanner;

import net.minecraft.nbt.NbtType;

public interface SimpleNbtScanner extends NbtScanner {
	public static final SimpleNbtScanner NOOP = null;
	default NbtScanner.Result visitEnd() { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitString(String value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitByte(byte value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitShort(short value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitInt(int value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitLong(long value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitFloat(float value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitDouble(double value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitByteArray(byte[] value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitIntArray(int[] value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitLongArray(long[] value) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result visitListMeta(NbtType<?> entryType, int length) { throw new UnsupportedOperationException(); }
	default NbtScanner.NestedResult startListItem(NbtType<?> type, int index) { throw new UnsupportedOperationException(); }
	default NbtScanner.NestedResult visitSubNbtType(NbtType<?> type) { throw new UnsupportedOperationException(); }
	default NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) { throw new UnsupportedOperationException(); }
	default NbtScanner.Result endNested() { throw new UnsupportedOperationException(); }
	default NbtScanner.Result start(NbtType<?> rootType) { throw new UnsupportedOperationException(); }
}
