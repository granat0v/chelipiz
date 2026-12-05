package com.mojang.blaze3d.buffers;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

public abstract class GpuBuffer implements AutoCloseable {
	public static int USAGE_MAP_READ;
	public static int USAGE_MAP_WRITE;
	public static int USAGE_HINT_CLIENT_STORAGE;
	public static int USAGE_COPY_DST;
	public static int USAGE_COPY_SRC;
	public static int USAGE_VERTEX;
	public static int USAGE_INDEX;
	public static int USAGE_UNIFORM;
	public static int USAGE_UNIFORM_TEXEL_BUFFER;
	private int usage;
	private long size;
	public GpuBuffer(int usage, long size) { throw new UnsupportedOperationException(); }
	public long size() { throw new UnsupportedOperationException(); }
	public int usage() { throw new UnsupportedOperationException(); }
	public abstract boolean isClosed();
	public abstract void close();
	public GpuBufferSlice slice(long offset, long length) { throw new UnsupportedOperationException(); }
	public GpuBufferSlice slice() { throw new UnsupportedOperationException(); }
	public interface MappedView extends AutoCloseable {
		ByteBuffer data();
		void close();
	}
	public @interface Usage {
	}
	public GpuBuffer() {}
}
