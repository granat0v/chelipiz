package net.minecraft.nbt;

import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.nbt.visitor.NbtElementVisitor;
import net.minecraft.nbt.visitor.StringNbtWriter;
import org.apache.commons.lang3.ArrayUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;

public final class NbtIntArray implements AbstractNbtList {
	private static int SIZE;
	private static int BYTES_PER_ELEMENT;
	public static NbtType<NbtIntArray> TYPE;
	private int[] value;
	public NbtIntArray(int[] value) { throw new UnsupportedOperationException(); }
	public void write(DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public int getSizeInBytes() { throw new UnsupportedOperationException(); }
	public byte getType() { throw new UnsupportedOperationException(); }
	public NbtType<NbtIntArray> getNbtType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public NbtIntArray copy() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public int[] getIntArray() { throw new UnsupportedOperationException(); }
	public void accept(NbtElementVisitor visitor) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public NbtInt get(int index) { throw new UnsupportedOperationException(); }
	public boolean setElement(int index, NbtElement element) { throw new UnsupportedOperationException(); }
	public boolean addElement(int index, NbtElement element) { throw new UnsupportedOperationException(); }
	public NbtInt remove(int index) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public Optional<int[]> asIntArray() { throw new UnsupportedOperationException(); }
	public NbtScanner.Result doAccept(NbtScanner visitor) { throw new UnsupportedOperationException(); }
	public NbtIntArray() {}
}
