package com.mojang.blaze3d.systems;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.platform.GLX;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.DynamicUniforms;
import net.minecraft.client.gl.GlBackend;
import net.minecraft.client.gl.SamplerCache;
import net.minecraft.client.gl.ScissorState;
import net.minecraft.client.gl.ShaderSourceGetter;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.tracy.TracyFrameCapturer;
import net.minecraft.util.TimeSupplier;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.DeobfuscateClass;
import net.minecraft.util.collection.ArrayListDeque;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.IntConsumer;

public class RenderSystem {
	static Logger LOGGER;
	public static int MINIMUM_ATLAS_TEXTURE_SIZE;
	public static int PROJECTION_MATRIX_UBO_SIZE;
	private static Thread renderThread;
	private static GpuDevice DEVICE;
	private static double lastDrawTime;
	private static RenderSystem.ShapeIndexBuffer sharedSequential;
	private static RenderSystem.ShapeIndexBuffer sharedSequentialQuad;
	private static RenderSystem.ShapeIndexBuffer sharedSequentialLines;
	private static ProjectionType projectionType;
	private static ProjectionType savedProjectionType;
	private static Matrix4fStack modelViewStack;
	private static GpuBufferSlice shaderFog;
	private static GpuBufferSlice shaderLightDirections;
	private static GpuBufferSlice projectionMatrixBuffer;
	private static GpuBufferSlice savedProjectionMatrixBuffer;
	private static String apiDescription;
	private static AtomicLong pollEventsWaitStart;
	private static AtomicBoolean pollingEvents;
	private static ArrayListDeque<RenderSystem.Task> PENDING_FENCES;
	public static GpuTextureView outputColorTextureOverride;
	public static GpuTextureView outputDepthTextureOverride;
	private static GpuBuffer globalSettingsUniform;
	private static DynamicUniforms dynamicUniforms;
	private static ScissorState scissorStateForRenderTypeDraws;
	private static SamplerCache samplerCache;
	public static SamplerCache getSamplerCache() { throw new UnsupportedOperationException(); }
	public static void initRenderThread() { throw new UnsupportedOperationException(); }
	public static boolean isOnRenderThread() { throw new UnsupportedOperationException(); }
	public static void assertOnRenderThread() { throw new UnsupportedOperationException(); }
	private static IllegalStateException constructThreadException() { throw new UnsupportedOperationException(); }
	private static void pollEvents() { throw new UnsupportedOperationException(); }
	public static boolean isFrozenAtPollEvents() { throw new UnsupportedOperationException(); }
	public static void flipFrame(Window window, TracyFrameCapturer capturer) { throw new UnsupportedOperationException(); }
	public static void limitDisplayFPS(int fps) { throw new UnsupportedOperationException(); }
	public static void setShaderFog(GpuBufferSlice shaderFog) { throw new UnsupportedOperationException(); }
	public static GpuBufferSlice getShaderFog() { throw new UnsupportedOperationException(); }
	public static void setShaderLights(GpuBufferSlice shaderLightDirections) { throw new UnsupportedOperationException(); }
	public static GpuBufferSlice getShaderLights() { throw new UnsupportedOperationException(); }
	public static void enableScissorForRenderTypeDraws(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public static void disableScissorForRenderTypeDraws() { throw new UnsupportedOperationException(); }
	public static ScissorState getScissorStateForRenderTypeDraws() { throw new UnsupportedOperationException(); }
	public static String getBackendDescription() { throw new UnsupportedOperationException(); }
	public static String getApiDescription() { throw new UnsupportedOperationException(); }
	public static TimeSupplier.Nanoseconds initBackendSystem() { throw new UnsupportedOperationException(); }
	public static void initRenderer(long windowHandle, int debugVerbosity, boolean sync, ShaderSourceGetter shaderSourceGetter, boolean renderDebugLabels) { throw new UnsupportedOperationException(); }
	public static void setErrorCallback(GLFWErrorCallbackI callback) { throw new UnsupportedOperationException(); }
	public static void setupDefaultState() { throw new UnsupportedOperationException(); }
	public static void setProjectionMatrix(GpuBufferSlice projectionMatrixBuffer, ProjectionType projectionType) { throw new UnsupportedOperationException(); }
	public static void backupProjectionMatrix() { throw new UnsupportedOperationException(); }
	public static void restoreProjectionMatrix() { throw new UnsupportedOperationException(); }
	public static GpuBufferSlice getProjectionMatrixBuffer() { throw new UnsupportedOperationException(); }
	public static Matrix4f getModelViewMatrix() { throw new UnsupportedOperationException(); }
	public static Matrix4fStack getModelViewStack() { throw new UnsupportedOperationException(); }
	public static RenderSystem.ShapeIndexBuffer getSequentialBuffer(VertexFormat.DrawMode drawMode) { throw new UnsupportedOperationException(); }
	public static void setGlobalSettingsUniform(GpuBuffer globalSettingsUniform) { throw new UnsupportedOperationException(); }
	public static GpuBuffer getGlobalSettingsUniform() { throw new UnsupportedOperationException(); }
	public static ProjectionType getProjectionType() { throw new UnsupportedOperationException(); }
	public static void queueFencedTask(Runnable task) { throw new UnsupportedOperationException(); }
	public static void executePendingTasks() { throw new UnsupportedOperationException(); }
	public static GpuDevice getDevice() { throw new UnsupportedOperationException(); }
	public static GpuDevice tryGetDevice() { throw new UnsupportedOperationException(); }
	public static DynamicUniforms getDynamicUniforms() { throw new UnsupportedOperationException(); }
	public static void bindDefaultUniforms(RenderPass pass) { throw new UnsupportedOperationException(); }
	public static final class ShapeIndexBuffer {
		private int vertexCountInShape;
		private int vertexCountInTriangulated;
		private RenderSystem.ShapeIndexBuffer.Triangulator triangulator;
		private GpuBuffer indexBuffer;
		private VertexFormat.IndexType indexType;
		private int size;
		public ShapeIndexBuffer(int vertexCountInShape, int vertexCountInTriangulated, RenderSystem.ShapeIndexBuffer.Triangulator triangulator) { throw new UnsupportedOperationException(); }
		public boolean isLargeEnough(int requiredSize) { throw new UnsupportedOperationException(); }
		public GpuBuffer getIndexBuffer(int requiredSize) { throw new UnsupportedOperationException(); }
		private void grow(int requiredSize) { throw new UnsupportedOperationException(); }
		private it.unimi.dsi.fastutil.ints.IntConsumer getIndexConsumer(ByteBuffer buffer) { throw new UnsupportedOperationException(); }
		public VertexFormat.IndexType getIndexType() { throw new UnsupportedOperationException(); }
		interface Triangulator {
			void accept(it.unimi.dsi.fastutil.ints.IntConsumer indexConsumer, int firstVertexIndex);
		}
		public ShapeIndexBuffer() {}
	}
	record Task(Runnable callback, GpuFence fence) {
	}
}
