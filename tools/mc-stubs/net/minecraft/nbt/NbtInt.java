package net.minecraft.nbt;

import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.nbt.visitor.NbtElementVisitor;
import net.minecraft.nbt.visitor.StringNbtWriter;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public record NbtInt(int value) implements AbstractNbtNumber {
	private static int SIZE;
	public static NbtType<NbtInt> TYPE;
	public static NbtInt of(int value) { throw new UnsupportedOperationException(); }
	public void write(DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public int getSizeInBytes() { throw new UnsupportedOperationException(); }
	public byte getType() { throw new UnsupportedOperationException(); }
	public NbtType<NbtInt> getNbtType() { throw new UnsupportedOperationException(); }
	public NbtInt copy() { throw new UnsupportedOperationException(); }
	public void accept(NbtElementVisitor visitor) { throw new UnsupportedOperationException(); }
	public long longValue() { throw new UnsupportedOperationException(); }
	public int intValue() { throw new UnsupportedOperationException(); }
	public short shortValue() { throw new UnsupportedOperationException(); }
	public byte byteValue() { throw new UnsupportedOperationException(); }
	public double doubleValue() { throw new UnsupportedOperationException(); }
	public float floatValue() { throw new UnsupportedOperationException(); }
	public Number numberValue() { throw new UnsupportedOperationException(); }
	public NbtScanner.Result doAccept(NbtScanner visitor) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	static class Cache {
		static int MIN;
		static int MAX;
		static NbtInt[] VALUES;
		public Cache() { throw new UnsupportedOperationException(); }
	}
}
