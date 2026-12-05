package net.minecraft.util;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HexFormat;

public record PngMetadata(int width, int height) {
	private static HexFormat HEX_FORMAT;
	private static long PNG_SIGNATURE;
	private static int IHDR_CHUNK_TYPE;
	private static int IHDR_CHUNK_LENGTH;
	private static int MIN_HEADER_SIZE;
	public static PngMetadata fromStream(InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	public static PngMetadata fromBytes(byte[] bytes) throws IOException { throw new UnsupportedOperationException(); }
	public static void validate(ByteBuffer buf) throws IOException { throw new UnsupportedOperationException(); }
}
