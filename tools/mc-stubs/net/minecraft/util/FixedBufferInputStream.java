package net.minecraft.util;

import java.io.IOException;
import java.io.InputStream;

public class FixedBufferInputStream extends InputStream {
	private static int DEFAULT_BUFFER_SIZE;
	private InputStream stream;
	private byte[] buffer;
	private int end;
	private int start;
	public FixedBufferInputStream(InputStream stream) { throw new UnsupportedOperationException(); }
	public FixedBufferInputStream(InputStream stream, int size) { throw new UnsupportedOperationException(); }
	public int read() throws IOException { throw new UnsupportedOperationException(); }
	public int read(byte[] dest, int offset, int length) throws IOException { throw new UnsupportedOperationException(); }
	public long skip(long count) throws IOException { throw new UnsupportedOperationException(); }
	public int available() throws IOException { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	private int getAvailableBuffer() { throw new UnsupportedOperationException(); }
	private void fill() throws IOException { throw new UnsupportedOperationException(); }
	public FixedBufferInputStream() {}
}
