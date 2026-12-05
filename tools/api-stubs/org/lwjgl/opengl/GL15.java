package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;

/** Compile-time stub of LWJGL GL15 (only members Aquamarine uses). */
public final class GL15 {
    private GL15() {}
    public static final int GL_ARRAY_BUFFER = 0x8892;
    public static final int GL_ELEMENT_ARRAY_BUFFER = 0x8893;
    public static final int GL_ARRAY_BUFFER_BINDING = 0x8894;
    public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING = 0x8895;
    public static final int GL_READ_ONLY = 0x88B8;
    public static final int GL_WRITE_ONLY = 0x88B9;
    public static final int GL_READ_WRITE = 0x88BA;
    public static final int GL_BUFFER_SIZE = 0x8764;
    public static final int GL_BUFFER_USAGE = 0x8765;
    public static final int GL_BUFFER_MAPPED = 0x88BC;
    public static final int GL_BUFFER_ACCESS = 0x88BB;
    public static final int GL_BUFFER_MAP_POINTER = 0x88BD;
    public static final int GL_STREAM_DRAW = 0x88E0;
    public static final int GL_STREAM_READ = 0x88E1;
    public static final int GL_STREAM_COPY = 0x88E2;
    public static final int GL_STATIC_DRAW = 0x88E4;
    public static final int GL_STATIC_READ = 0x88E5;
    public static final int GL_STATIC_COPY = 0x88E6;
    public static final int GL_DYNAMIC_DRAW = 0x88E8;
    public static final int GL_DYNAMIC_READ = 0x88E9;
    public static final int GL_DYNAMIC_COPY = 0x88EA;
    public static final int GL_SAMPLES_PASSED = 0x8914;
    public static final int GL_QUERY_COUNTER_BITS = 0x8864;
    public static final int GL_CURRENT_QUERY = 0x8865;
    public static final int GL_QUERY_RESULT = 0x8866;
    public static final int GL_QUERY_RESULT_AVAILABLE = 0x8867;

    public static int glGenBuffers() { return 0; }
    public static void glDeleteBuffers(int buffer) {}
    public static void glDeleteBuffers(int[] buffers) {}
    public static void glBindBuffer(int target, int buffer) {}
    public static void glBufferData(int target, long size, int usage) {}
    public static void glBufferData(int target, ByteBuffer data, int usage) {}
    public static void glBufferData(int target, FloatBuffer data, int usage) {}
    public static void glBufferData(int target, IntBuffer data, int usage) {}
    public static void glBufferSubData(int target, long offset, ByteBuffer data) {}
    public static void glBufferSubData(int target, long offset, FloatBuffer data) {}
    public static void glBufferSubData(int target, long offset, IntBuffer data) {}
    public static ByteBuffer glMapBuffer(int target, int access) { return null; }
    public static boolean glUnmapBuffer(int target) { return false; }
    public static void glGetBufferSubData(int target, long offset, ByteBuffer data) {}
    public static void glGetBufferParameteriv(int target, int pname, IntBuffer params) {}
    public static void glDrawArraysInstanced(int mode, int first, int count, int instancecount) {}
    public static void glDrawElementsInstanced(int mode, int count, int type, ByteBuffer indices, int instancecount) {}
    public static void glDrawElementsInstanced(int mode, int count, int type, long indices, int instancecount) {}
    public static int glGenQueries() { return 0; }
    public static void glDeleteQueries(int id) {}
    public static void glBeginQuery(int target, int id) {}
    public static void glEndQuery(int target) {}
    public static void glGetQueryObjectiv(int id, int pname, IntBuffer params) {}
    public static void glGetQueryObjectui64v(int id, int pname, LongBuffer params) {}
    public static void glGetQueryObjecti64v(int id, int pname, LongBuffer params) {}
}
