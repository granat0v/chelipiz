package org.lwjgl;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public final class BufferUtils {
	private BufferUtils() {}
	public static ByteBuffer createByteBuffer(int size) { return ByteBuffer.allocateDirect(size); }
	public static FloatBuffer createFloatBuffer(int size) { return ByteBuffer.allocateDirect(size * 4).asFloatBuffer(); }
	public static IntBuffer createIntBuffer(int size) { return ByteBuffer.allocateDirect(size * 4).asIntBuffer(); }
}
