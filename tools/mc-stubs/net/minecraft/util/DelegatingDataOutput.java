package net.minecraft.util;

import net.minecraft.util.annotation.SuppressLinter;
import java.io.DataOutput;
import java.io.IOException;

public class DelegatingDataOutput implements DataOutput {
	private DataOutput delegate;
	public DelegatingDataOutput(DataOutput delegate) { throw new UnsupportedOperationException(); }
	public void write(int value) throws IOException { throw new UnsupportedOperationException(); }
	public void write(byte[] bytes) throws IOException { throw new UnsupportedOperationException(); }
	public void write(byte[] bytes, int offset, int length) throws IOException { throw new UnsupportedOperationException(); }
	public void writeBoolean(boolean value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeByte(int value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeShort(int value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeChar(int value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeInt(int value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeLong(long value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeFloat(float value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeDouble(double value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeBytes(String string) throws IOException { throw new UnsupportedOperationException(); }
	public void writeChars(String string) throws IOException { throw new UnsupportedOperationException(); }
	public void writeUTF(String string) throws IOException { throw new UnsupportedOperationException(); }
	public DelegatingDataOutput() {}
}
