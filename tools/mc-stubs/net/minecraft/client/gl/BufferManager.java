package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.opengl.GlStateManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.*;
import java.nio.ByteBuffer;
import java.util.Set;

public abstract class BufferManager {
	public static BufferManager create(GLCapabilities capabilities, Set<String> usedCapabilities, GpuDeviceInfo deviceInfo) { throw new UnsupportedOperationException(); }
	abstract int createBuffer();
	abstract void setBufferData(int buffer, long size, int usage);
	abstract void setBufferData(int buffer, ByteBuffer data, int usage);
	abstract void setBufferSubData(int buffer, long offset, ByteBuffer data, int usage);
	abstract void setBufferStorage(int buffer, long size, int usage);
	abstract void setBufferStorage(int buffer, ByteBuffer data, int usage);
	abstract ByteBuffer mapBufferRange(int buffer, long offset, long length, int access, int usage);
	abstract void unmapBuffer(int buffer, int usage);
	public abstract int createFramebuffer();
	public abstract void setupFramebuffer(int framebuffer, int colorAttachment, int depthAttachment, int mipLevel, int bindTarget);
	abstract void setupBlitFramebuffer(int readFramebuffer, int writeFramebuffer, int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter);
	abstract void flushMappedBufferRange(int buffer, long offset, long length, int usage);
	abstract void copyBufferSubData(int fromBuffer, int toBuffer, long readOffset, long writeOffset, long size);
	static class ARBBufferManager extends BufferManager {
		int createBuffer() { throw new UnsupportedOperationException(); }
		void setBufferData(int buffer, long size, int usage) { throw new UnsupportedOperationException(); }
		void setBufferData(int buffer, ByteBuffer data, int usage) { throw new UnsupportedOperationException(); }
		void setBufferSubData(int buffer, long offset, ByteBuffer data, int usage) { throw new UnsupportedOperationException(); }
		void setBufferStorage(int buffer, long size, int usage) { throw new UnsupportedOperationException(); }
		void setBufferStorage(int buffer, ByteBuffer data, int usage) { throw new UnsupportedOperationException(); }
		ByteBuffer mapBufferRange(int buffer, long offset, long length, int access, int usage) { throw new UnsupportedOperationException(); }
		void unmapBuffer(int buffer, int usage) { throw new UnsupportedOperationException(); }
		public int createFramebuffer() { throw new UnsupportedOperationException(); }
		public void setupFramebuffer(int framebuffer, int colorAttachment, int depthAttachment, int mipLevel, int bindTarget) { throw new UnsupportedOperationException(); }
		public void setupBlitFramebuffer(int readFramebuffer, int writeFramebuffer, int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter) { throw new UnsupportedOperationException(); }
		void flushMappedBufferRange(int buffer, long offset, long length, int usage) { throw new UnsupportedOperationException(); }
		void copyBufferSubData(int fromBuffer, int toBuffer, long readOffset, long writeOffset, long size) { throw new UnsupportedOperationException(); }
	}
	static class DefaultBufferManager extends BufferManager {
		private int getTarget(int usage) { throw new UnsupportedOperationException(); }
		int createBuffer() { throw new UnsupportedOperationException(); }
		void setBufferData(int buffer, long size, int usage) { throw new UnsupportedOperationException(); }
		void setBufferData(int buffer, ByteBuffer data, int usage) { throw new UnsupportedOperationException(); }
		void setBufferSubData(int buffer, long offset, ByteBuffer data, int usage) { throw new UnsupportedOperationException(); }
		void setBufferStorage(int buffer, long size, int usage) { throw new UnsupportedOperationException(); }
		void setBufferStorage(int buffer, ByteBuffer data, int usage) { throw new UnsupportedOperationException(); }
		ByteBuffer mapBufferRange(int buffer, long offset, long length, int access, int usage) { throw new UnsupportedOperationException(); }
		void unmapBuffer(int buffer, int usage) { throw new UnsupportedOperationException(); }
		void flushMappedBufferRange(int buffer, long offset, long length, int usage) { throw new UnsupportedOperationException(); }
		void copyBufferSubData(int fromBuffer, int toBuffer, long readOffset, long writeOffset, long size) { throw new UnsupportedOperationException(); }
		public int createFramebuffer() { throw new UnsupportedOperationException(); }
		public void setupFramebuffer(int framebuffer, int colorAttachment, int depthAttachment, int mipLevel, int bindTarget) { throw new UnsupportedOperationException(); }
		public void setupBlitFramebuffer(int readFramebuffer, int writeFramebuffer, int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter) { throw new UnsupportedOperationException(); }
	}
}
