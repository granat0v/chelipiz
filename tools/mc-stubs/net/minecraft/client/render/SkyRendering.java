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
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.texture.*;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.MoonPhase;
import net.minecraft.world.attribute.EnvironmentAttributeInterpolator;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.dimension.DimensionType;
import org.joml.*;
import java.lang.Math;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class SkyRendering implements AutoCloseable {
	private static Identifier SUN_TEXTURE;
	private static Identifier END_FLASH_TEXTURE;
	private static Identifier END_SKY_TEXTURE;
	private static float SKY_DISC_RADIUS;
	private static int SKY_DISC_VERTEX_COUNT;
	private static int STAR_COUNT;
	private static float SUN_SCALE;
	private static float SUN_HEIGHT;
	private static float MOON_SCALE;
	private static float MOON_HEIGHT;
	private static int SUNRISE_SEGMENT_COUNT;
	private static int QUAD_INDEX_COUNT;
	private static float END_FLASH_HEIGHT;
	private static float END_FLASH_SCALE;
	private SpriteAtlasTexture celestialAtlasTexture;
	private GpuBuffer starVertexBuffer;
	private GpuBuffer topSkyVertexBuffer;
	private GpuBuffer bottomSkyVertexBuffer;
	private GpuBuffer endSkyVertexBuffer;
	private GpuBuffer sunVertexBuffer;
	private GpuBuffer moonPhaseVertexBuffer;
	private GpuBuffer sunRiseVertexBuffer;
	private GpuBuffer endFlashVertexBuffer;
	private RenderSystem.ShapeIndexBuffer indexBuffer2;
	private AbstractTexture endSkyTexture;
	private int starIndexCount;
	public SkyRendering(TextureManager textureManager, AtlasManager atlasManager) { throw new UnsupportedOperationException(); }
	private AbstractTexture bindTexture(TextureManager textureManager, Identifier texture) { throw new UnsupportedOperationException(); }
	private GpuBuffer createSunRise() { throw new UnsupportedOperationException(); }
	private static GpuBuffer createSun(SpriteAtlasTexture atlas) { throw new UnsupportedOperationException(); }
	private static GpuBuffer createEndFlash(SpriteAtlasTexture atlas) { throw new UnsupportedOperationException(); }
	private static GpuBuffer createQuadVertexBuffer(String description, Sprite sprite) { throw new UnsupportedOperationException(); }
	private static GpuBuffer createMoonPhases(SpriteAtlasTexture atlas) { throw new UnsupportedOperationException(); }
	private GpuBuffer createStars() { throw new UnsupportedOperationException(); }
	private void createSky(VertexConsumer vertexConsumer, float height) { throw new UnsupportedOperationException(); }
	private static GpuBuffer createEndSky() { throw new UnsupportedOperationException(); }
	public void renderTopSky(int i) { throw new UnsupportedOperationException(); }
	public void updateRenderState(ClientWorld world, float tickProgress, Camera camera, SkyRenderState state) { throw new UnsupportedOperationException(); }
	private boolean isSkyDark(float tickProgress, ClientWorld world) { throw new UnsupportedOperationException(); }
	public void renderSkyDark() { throw new UnsupportedOperationException(); }
	public void renderCelestialBodies(MatrixStack matrices, float sunAngle, float moonAngle, float starAngle, MoonPhase moonPhase, float alpha, float starBrightness) { throw new UnsupportedOperationException(); }
	private void renderSun(float alpha, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	private void renderMoon(MoonPhase moonPhase, float alpha, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	private void renderStars(float brightness, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public void renderGlowingSky(MatrixStack matrices, float solarAngle, int color) { throw new UnsupportedOperationException(); }
	public void renderEndSky() { throw new UnsupportedOperationException(); }
	public void drawEndLightFlash(MatrixStack matrices, float intensity, float pitch, float yaw) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public SkyRendering() {}
}
