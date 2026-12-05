package net.minecraft.client.particle;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.LayeredCustomCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.BufferAllocator;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class BillboardParticleSubmittable implements OrderedRenderCommandQueue.LayeredCustom, Submittable {
	private static int INITIAL_BUFFER_MAX_LENGTH;
	private static int BUFFER_FLOAT_FIELDS;
	private static int BUFFER_INT_FIELDS;
	private Map<BillboardParticle.RenderType, BillboardParticleSubmittable.Vertices> bufferByType;
	private int particles;
	public void render(BillboardParticle.RenderType renderType, float x, float y, float z, float rotationX, float rotationY, float rotationZ, float rotationW, float size, float minU, float maxU, float minV, float maxV, int color, int brightness) { throw new UnsupportedOperationException(); }
	public void onFrameEnd() { throw new UnsupportedOperationException(); }
	public BillboardParticleSubmittable.Buffers submit(LayeredCustomCommandRenderer.VerticesCache cache) { throw new UnsupportedOperationException(); }
	public void render(BillboardParticleSubmittable.Buffers buffers, LayeredCustomCommandRenderer.VerticesCache cache, RenderPass renderPass, TextureManager manager, boolean translucent) { throw new UnsupportedOperationException(); }
	protected void drawFace(VertexConsumer vertexConsumer, float x, float y, float z, float rotationX, float rotationY, float rotationZ, float rotationW, float size, float minU, float maxU, float minV, float maxV, int color, int brightness) { throw new UnsupportedOperationException(); }
	private void renderVertex(VertexConsumer vertexConsumer, Quaternionf rotation, float x, float y, float z, float localX, float localY, float size, float u, float v, int color, int brightness) { throw new UnsupportedOperationException(); }
	public void submit(OrderedRenderCommandQueue queue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public record Buffers(int indexCount, GpuBufferSlice dynamicTransforms, Map<BillboardParticle.RenderType, BillboardParticleSubmittable.Layer> layers) {
	}
	public interface Consumer {
		void consume(float x, float y, float z, float rotationX, float rotationY, float rotationZ, float rotationW, float size, float minU, float maxU, float minV, float maxV, int color, int brightness);
	}
	public record Layer(int vertexOffset, int indexCount) {
	}
	static class Vertices {
		private int maxVertices;
		private float[] floatData;
		private int[] intData;
		private int nextVertexIndex;
		public void vertex(float x, float y, float z, float rotationX, float rotationY, float rotationZ, float rotationW, float size, float minU, float maxU, float minV, float maxV, int color, int brightness) { throw new UnsupportedOperationException(); }
		public void render(BillboardParticleSubmittable.Consumer consumer) { throw new UnsupportedOperationException(); }
		public void reset() { throw new UnsupportedOperationException(); }
		public int nextVertexIndex() { throw new UnsupportedOperationException(); }
		private void increaseCapacity() { throw new UnsupportedOperationException(); }
	}
}
