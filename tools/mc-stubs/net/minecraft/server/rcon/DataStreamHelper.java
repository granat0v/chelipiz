package net.minecraft.server.rcon;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class DataStreamHelper {
	private ByteArrayOutputStream byteArrayOutputStream;
	private DataOutputStream dataOutputStream;
	public DataStreamHelper(int size) { throw new UnsupportedOperationException(); }
	public void write(byte[] values) throws IOException { throw new UnsupportedOperationException(); }
	public void writeBytes(String value) throws IOException { throw new UnsupportedOperationException(); }
	public void write(int value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeShort(short value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeInt(int value) throws IOException { throw new UnsupportedOperationException(); }
	public void writeFloat(float value) throws IOException { throw new UnsupportedOperationException(); }
	public byte[] bytes() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public DataStreamHelper() {}
}
