package net.minecraft.nbt;

import net.minecraft.nbt.scanner.NbtScanner;
import net.minecraft.nbt.visitor.NbtElementVisitor;
import net.minecraft.nbt.visitor.StringNbtWriter;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Optional;

public record NbtString(String value) implements NbtPrimitive {
	private static int SIZE;
	public static NbtType<NbtString> TYPE;
	private static NbtString EMPTY;
	public static void skip(DataInput input) throws IOException { throw new UnsupportedOperationException(); }
	public static NbtString of(String value) { throw new UnsupportedOperationException(); }
	public void write(DataOutput output) throws IOException { throw new UnsupportedOperationException(); }
	public int getSizeInBytes() { throw new UnsupportedOperationException(); }
	public byte getType() { throw new UnsupportedOperationException(); }
	public NbtType<NbtString> getNbtType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public NbtString copy() { throw new UnsupportedOperationException(); }
	public Optional<String> asString() { throw new UnsupportedOperationException(); }
	public void accept(NbtElementVisitor visitor) { throw new UnsupportedOperationException(); }
	public static String escape(String value) { throw new UnsupportedOperationException(); }
	public static void appendEscaped(String value, StringBuilder builder) { throw new UnsupportedOperationException(); }
	public static String escapeUnquoted(String value) { throw new UnsupportedOperationException(); }
	public static void appendEscapedWithoutQuoting(String value, StringBuilder builder) { throw new UnsupportedOperationException(); }
	public NbtScanner.Result doAccept(NbtScanner visitor) { throw new UnsupportedOperationException(); }
}
