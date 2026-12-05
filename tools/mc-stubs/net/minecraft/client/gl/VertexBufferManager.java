package net.minecraft.client.gl;

import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.ARBVertexAttribBinding;
import org.lwjgl.opengl.GLCapabilities;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class VertexBufferManager {
	private static int GL_ARRAY_BUFFER;
	private static int GL_VENDOR;
	private static int GL_VERSION;
	public static VertexBufferManager create(GLCapabilities capabilities, DebugLabelManager labeler, Set<String> usedCapabilities) { throw new UnsupportedOperationException(); }
	public abstract void setupBuffer(VertexFormat format, GlGpuBuffer into);
	static class ARBVertexBufferManager extends VertexBufferManager {
		private Map<VertexFormat, AllocatedBuffer> cache;
		private DebugLabelManager labeler;
		private boolean applyMesaWorkaround;
		public ARBVertexBufferManager(DebugLabelManager labeler) { throw new UnsupportedOperationException(); }
		public void setupBuffer(VertexFormat format, GlGpuBuffer into) { throw new UnsupportedOperationException(); }
		public ARBVertexBufferManager() {}
	}
	static class DefaultVertexBufferManager extends VertexBufferManager {
		private Map<VertexFormat, AllocatedBuffer> cache;
		private DebugLabelManager labeler;
		public DefaultVertexBufferManager(DebugLabelManager labeler) { throw new UnsupportedOperationException(); }
		public void setupBuffer(VertexFormat format, GlGpuBuffer into) { throw new UnsupportedOperationException(); }
		private static void setupAttributes(VertexFormat format, boolean vaoIsNew) { throw new UnsupportedOperationException(); }
		public DefaultVertexBufferManager() {}
	}
	public static class AllocatedBuffer {
		public int glId;
		public VertexFormat vertexFormat;
		public GlGpuBuffer buffer;
		public AllocatedBuffer(int glId, VertexFormat vertexFormat, GlGpuBuffer buffer) { throw new UnsupportedOperationException(); }
		public AllocatedBuffer() {}
	}
}
