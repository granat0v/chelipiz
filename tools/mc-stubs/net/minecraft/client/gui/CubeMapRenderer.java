package net.minecraft.client.gui;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.ProjectionMatrix3;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.CubemapTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class CubeMapRenderer implements AutoCloseable {
	private static int FACES_COUNT;
	private GpuBuffer buffer;
	private ProjectionMatrix3 projectionMatrix;
	private Identifier id;
	public CubeMapRenderer(Identifier id) { throw new UnsupportedOperationException(); }
	public void draw(MinecraftClient client, float x, float y) { throw new UnsupportedOperationException(); }
	private static GpuBuffer upload() { throw new UnsupportedOperationException(); }
	public void registerTextures(TextureManager textureManager) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public CubeMapRenderer() {}
}
