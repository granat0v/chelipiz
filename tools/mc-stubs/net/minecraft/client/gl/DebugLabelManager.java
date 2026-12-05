package net.minecraft.client.gl;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.util.StringHelper;
import org.lwjgl.opengl.EXTDebugLabel;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.KHRDebug;
import org.slf4j.Logger;
import java.util.Set;
import java.util.function.Supplier;

public abstract class DebugLabelManager {
	private static Logger LOGGER;
	public static DebugLabelManager create(GLCapabilities capabilities, boolean debugEnabled, Set<String> usedCapabilities) { throw new UnsupportedOperationException(); }
	public void labelGlGpuBuffer(GlGpuBuffer buffer) { throw new UnsupportedOperationException(); }
	public void labelGlTexture(GlTexture texture) { throw new UnsupportedOperationException(); }
	public void labelCompiledShader(CompiledShader shader) { throw new UnsupportedOperationException(); }
	public void labelShaderProgram(ShaderProgram program) { throw new UnsupportedOperationException(); }
	public void labelAllocatedBuffer(VertexBufferManager.AllocatedBuffer buffer) { throw new UnsupportedOperationException(); }
	public void pushDebugGroup(Supplier<String> labelGetter) { throw new UnsupportedOperationException(); }
	public void popDebugGroup() { throw new UnsupportedOperationException(); }
	public boolean isUsable() { throw new UnsupportedOperationException(); }
	static class EXTDebugLabelManager extends DebugLabelManager {
		private static int MAX_LABEL_LENGTH;
		public void labelGlGpuBuffer(GlGpuBuffer buffer) { throw new UnsupportedOperationException(); }
		public void labelGlTexture(GlTexture texture) { throw new UnsupportedOperationException(); }
		public void labelCompiledShader(CompiledShader shader) { throw new UnsupportedOperationException(); }
		public void labelShaderProgram(ShaderProgram program) { throw new UnsupportedOperationException(); }
		public void labelAllocatedBuffer(VertexBufferManager.AllocatedBuffer buffer) { throw new UnsupportedOperationException(); }
		public boolean isUsable() { throw new UnsupportedOperationException(); }
	}
	static class KHRDebugLabelManager extends DebugLabelManager {
		private int maxLabelLength;
		public void labelGlGpuBuffer(GlGpuBuffer buffer) { throw new UnsupportedOperationException(); }
		public void labelGlTexture(GlTexture texture) { throw new UnsupportedOperationException(); }
		public void labelCompiledShader(CompiledShader shader) { throw new UnsupportedOperationException(); }
		public void labelShaderProgram(ShaderProgram program) { throw new UnsupportedOperationException(); }
		public void labelAllocatedBuffer(VertexBufferManager.AllocatedBuffer buffer) { throw new UnsupportedOperationException(); }
		public void pushDebugGroup(Supplier<String> labelGetter) { throw new UnsupportedOperationException(); }
		public void popDebugGroup() { throw new UnsupportedOperationException(); }
		public boolean isUsable() { throw new UnsupportedOperationException(); }
	}
	static class NoOpDebugLabelManager extends DebugLabelManager {
	}
}
