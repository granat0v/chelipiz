package com.mojang.blaze3d.opengl;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.jtracy.Plot;
import com.mojang.jtracy.TracyClient;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.MacWindowUtil;
import net.minecraft.util.annotation.DeobfuscateClass;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL32;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.stream.IntStream;

public class GlStateManager {
	private static Plot PLOT_TEXTURES;
	private static int numTextures;
	private static Plot PLOT_BUFFERS;
	private static int numBuffers;
	private static GlStateManager.BlendFuncState BLEND;
	private static GlStateManager.DepthTestState DEPTH;
	private static GlStateManager.CullFaceState CULL;
	private static GlStateManager.PolygonOffsetState POLY_OFFSET;
	private static GlStateManager.LogicOpState COLOR_LOGIC;
	private static GlStateManager.ScissorTestState SCISSOR;
	private static int activeTexture;
	private static int TEXTURE_COUNT;
	private static GlStateManager.Texture2DState[] TEXTURES;
	private static GlStateManager.ColorMask COLOR_MASK;
	private static int readFbo;
	private static int writeFbo;
	public static void _disableScissorTest() { throw new UnsupportedOperationException(); }
	public static void _enableScissorTest() { throw new UnsupportedOperationException(); }
	public static void _scissorBox(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public static void _disableDepthTest() { throw new UnsupportedOperationException(); }
	public static void _enableDepthTest() { throw new UnsupportedOperationException(); }
	public static void _depthFunc(int func) { throw new UnsupportedOperationException(); }
	public static void _depthMask(boolean mask) { throw new UnsupportedOperationException(); }
	public static void _disableBlend() { throw new UnsupportedOperationException(); }
	public static void _enableBlend() { throw new UnsupportedOperationException(); }
	public static void _blendFuncSeparate(int srcFactorRGB, int dstFactorRgb, int srcFactorAlpha, int dstFactorAlpha) { throw new UnsupportedOperationException(); }
	public static int glGetProgrami(int program, int pname) { throw new UnsupportedOperationException(); }
	public static void glAttachShader(int program, int shader) { throw new UnsupportedOperationException(); }
	public static void glDeleteShader(int shader) { throw new UnsupportedOperationException(); }
	public static int glCreateShader(int type) { throw new UnsupportedOperationException(); }
	public static void glShaderSource(int shader, String source) { throw new UnsupportedOperationException(); }
	public static void glCompileShader(int shader) { throw new UnsupportedOperationException(); }
	public static int glGetShaderi(int shader, int pname) { throw new UnsupportedOperationException(); }
	public static void _glUseProgram(int program) { throw new UnsupportedOperationException(); }
	public static int glCreateProgram() { throw new UnsupportedOperationException(); }
	public static void glDeleteProgram(int program) { throw new UnsupportedOperationException(); }
	public static void glLinkProgram(int program) { throw new UnsupportedOperationException(); }
	public static int _glGetUniformLocation(int program, CharSequence name) { throw new UnsupportedOperationException(); }
	public static void _glUniform1i(int location, int value) { throw new UnsupportedOperationException(); }
	public static void _glBindAttribLocation(int program, int index, CharSequence name) { throw new UnsupportedOperationException(); }
	public static void incrementTrackedBuffers() { throw new UnsupportedOperationException(); }
	public static int _glGenBuffers() { throw new UnsupportedOperationException(); }
	public static int _glGenVertexArrays() { throw new UnsupportedOperationException(); }
	public static void _glBindBuffer(int target, int buffer) { throw new UnsupportedOperationException(); }
	public static void _glBindVertexArray(int array) { throw new UnsupportedOperationException(); }
	public static void _glBufferData(int target, ByteBuffer data, int usage) { throw new UnsupportedOperationException(); }
	public static void _glBufferSubData(int target, long offset, ByteBuffer data) { throw new UnsupportedOperationException(); }
	public static void _glBufferData(int target, long size, int usage) { throw new UnsupportedOperationException(); }
	public static ByteBuffer _glMapBufferRange(int target, long offset, long range, int access) { throw new UnsupportedOperationException(); }
	public static void _glUnmapBuffer(int target) { throw new UnsupportedOperationException(); }
	public static void _glDeleteBuffers(int buffer) { throw new UnsupportedOperationException(); }
	public static void _glBindFramebuffer(int target, int framebuffer) { throw new UnsupportedOperationException(); }
	public static int getFrameBuffer(int target) { throw new UnsupportedOperationException(); }
	public static void _glBlitFrameBuffer(int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter) { throw new UnsupportedOperationException(); }
	public static void _glDeleteFramebuffers(int framebuffer) { throw new UnsupportedOperationException(); }
	public static int glGenFramebuffers() { throw new UnsupportedOperationException(); }
	public static void _glFramebufferTexture2D(int target, int attachment, int textureTarget, int texture, int level) { throw new UnsupportedOperationException(); }
	public static void glBlendFuncSeparate(int srcFactorRgb, int dstFactorRgb, int srcFactorAlpha, int dstFactorAlpha) { throw new UnsupportedOperationException(); }
	public static String glGetShaderInfoLog(int shader, int maxLength) { throw new UnsupportedOperationException(); }
	public static String glGetProgramInfoLog(int program, int maxLength) { throw new UnsupportedOperationException(); }
	public static void _enableCull() { throw new UnsupportedOperationException(); }
	public static void _disableCull() { throw new UnsupportedOperationException(); }
	public static void _polygonMode(int face, int mode) { throw new UnsupportedOperationException(); }
	public static void _enablePolygonOffset() { throw new UnsupportedOperationException(); }
	public static void _disablePolygonOffset() { throw new UnsupportedOperationException(); }
	public static void _polygonOffset(float factor, float units) { throw new UnsupportedOperationException(); }
	public static void _enableColorLogicOp() { throw new UnsupportedOperationException(); }
	public static void _disableColorLogicOp() { throw new UnsupportedOperationException(); }
	public static void _logicOp(int op) { throw new UnsupportedOperationException(); }
	public static void _activeTexture(int texture) { throw new UnsupportedOperationException(); }
	public static void _texParameter(int target, int pname, int param) { throw new UnsupportedOperationException(); }
	public static int _getTexLevelParameter(int target, int level, int pname) { throw new UnsupportedOperationException(); }
	public static int _genTexture() { throw new UnsupportedOperationException(); }
	public static void _deleteTexture(int texture) { throw new UnsupportedOperationException(); }
	public static void _bindTexture(int texture) { throw new UnsupportedOperationException(); }
	public static void _texImage2D(int target, int level, int internalFormat, int width, int height, int border, int format, int type, ByteBuffer byteBuffer) { throw new UnsupportedOperationException(); }
	public static void _texSubImage2D(int target, int level, int offsetX, int offsetY, int width, int height, int format, int type, long pixels) { throw new UnsupportedOperationException(); }
	public static void _texSubImage2D(int target, int level, int offsetX, int offsetY, int width, int height, int format, int type, ByteBuffer byteBuffer) { throw new UnsupportedOperationException(); }
	public static void _viewport(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public static void _colorMask(boolean red, boolean green, boolean blue, boolean alpha) { throw new UnsupportedOperationException(); }
	public static void _clear(int mask) { throw new UnsupportedOperationException(); }
	public static void _vertexAttribPointer(int index, int size, int type, boolean normalized, int stride, long pointer) { throw new UnsupportedOperationException(); }
	public static void _vertexAttribIPointer(int index, int size, int type, int stride, long pointer) { throw new UnsupportedOperationException(); }
	public static void _enableVertexAttribArray(int index) { throw new UnsupportedOperationException(); }
	public static void _drawElements(int mode, int type, int count, long indices) { throw new UnsupportedOperationException(); }
	public static void _drawArrays(int mode, int first, int count) { throw new UnsupportedOperationException(); }
	public static void _pixelStore(int pname, int param) { throw new UnsupportedOperationException(); }
	public static void _readPixels(int x, int y, int width, int height, int format, int type, long pixels) { throw new UnsupportedOperationException(); }
	public static int _getError() { throw new UnsupportedOperationException(); }
	public static void clearGlErrors() { throw new UnsupportedOperationException(); }
	public static String _getString(int name) { throw new UnsupportedOperationException(); }
	public static int _getInteger(int pname) { throw new UnsupportedOperationException(); }
	public static long _glFenceSync(int condition, int flags) { throw new UnsupportedOperationException(); }
	public static int _glClientWaitSync(long sync, int flags, long timeout) { throw new UnsupportedOperationException(); }
	public static void _glDeleteSync(long sync) { throw new UnsupportedOperationException(); }
	static class BlendFuncState {
		public GlStateManager.CapabilityTracker capState;
		public int srcFactorRgb;
		public int dstFactorRgb;
		public int srcFactorAlpha;
		public int dstFactorAlpha;
	}
	static class CapabilityTracker {
		private int cap;
		private boolean state;
		public CapabilityTracker(int cap) { throw new UnsupportedOperationException(); }
		public void disable() { throw new UnsupportedOperationException(); }
		public void enable() { throw new UnsupportedOperationException(); }
		public void setState(boolean newState) { throw new UnsupportedOperationException(); }
		public CapabilityTracker() {}
	}
	static class ColorMask {
		public boolean red;
		public boolean green;
		public boolean blue;
		public boolean alpha;
	}
	static class CullFaceState {
		public GlStateManager.CapabilityTracker capState;
	}
	static class DepthTestState {
		public GlStateManager.CapabilityTracker capState;
		public boolean mask;
		public int func;
	}
	static class LogicOpState {
		public GlStateManager.CapabilityTracker capState;
		public int op;
	}
	static class PolygonOffsetState {
		public GlStateManager.CapabilityTracker capFill;
		public float factor;
		public float units;
	}
	static class ScissorTestState {
		public GlStateManager.CapabilityTracker capState;
	}
	static class Texture2DState {
		public int boundTexture;
	}
}
