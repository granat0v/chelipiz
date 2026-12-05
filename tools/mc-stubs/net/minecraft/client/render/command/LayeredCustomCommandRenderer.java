package net.minecraft.client.render.command;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.particle.BillboardParticleSubmittable;
import net.minecraft.client.texture.TextureManager;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.*;

public class LayeredCustomCommandRenderer implements AutoCloseable {
	private Queue<LayeredCustomCommandRenderer.VerticesCache> availableBuffers;
	private List<LayeredCustomCommandRenderer.VerticesCache> usedBuffers;
	public void render(BatchingRenderCommandQueue queue) { throw new UnsupportedOperationException(); }
	public void end() { throw new UnsupportedOperationException(); }
	private void submitRenderPass(RenderPass renderPass) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public static class VerticesCache implements AutoCloseable {
		private MappableRingBuffer ringBuffer;
		public void write(ByteBuffer byteBuffer) { throw new UnsupportedOperationException(); }
		public GpuBuffer get() { throw new UnsupportedOperationException(); }
		void rotate() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
	}
}
