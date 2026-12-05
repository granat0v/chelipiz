package net.minecraft.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.state.WorldBorderRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.border.WorldBorder;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class WorldBorderRendering {
	public static Identifier FORCEFIELD;
	private boolean forceRefreshBuffers;
	private double lastUploadedBoundWest;
	private double lastUploadedBoundNorth;
	private double lastXMin;
	private double lastXMax;
	private double lastZMin;
	private double lastZMax;
	private GpuBuffer vertexBuffer;
	private RenderSystem.ShapeIndexBuffer indexBuffer;
	private void refreshDirectionBuffer(WorldBorderRenderState state, double viewDistanceBlocks, double z, double x, float farPlaneDistance, float vMin, float vMax) { throw new UnsupportedOperationException(); }
	public void updateRenderState(WorldBorder border, float tickProgress, Vec3d cameraPos, double viewDistanceBlocks, WorldBorderRenderState state) { throw new UnsupportedOperationException(); }
	public void render(WorldBorderRenderState state, Vec3d cameraPos, double viewDistanceBlocks, double farPlaneDistance) { throw new UnsupportedOperationException(); }
	public void markBuffersDirty() { throw new UnsupportedOperationException(); }
	private boolean shouldRefreshBuffers(WorldBorderRenderState state) { throw new UnsupportedOperationException(); }
}
