package net.minecraft.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.dimension.DimensionType;
import org.joml.Vector3f;
import java.util.OptionalInt;

public class LightmapTextureManager implements AutoCloseable {
	public static int MAX_LIGHT_COORDINATE;
	public static int MAX_SKY_LIGHT_COORDINATE;
	public static int MAX_BLOCK_LIGHT_COORDINATE;
	private static int BLOCK_LIGHT_STEP;
	private static int UBO_SIZE;
	private GpuTexture glTexture;
	private GpuTextureView glTextureView;
	private boolean dirty;
	private float flickerIntensity;
	private GameRenderer renderer;
	private MinecraftClient client;
	private MappableRingBuffer buffer;
	private Random random;
	public LightmapTextureManager(GameRenderer gameRenderer, MinecraftClient client) { throw new UnsupportedOperationException(); }
	public GpuTextureView getGlTextureView() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private float getDarkness(LivingEntity entity, float factor, float tickProgress) { throw new UnsupportedOperationException(); }
	public void update(float tickProgress) { throw new UnsupportedOperationException(); }
	public static float getBrightness(DimensionType type, int lightLevel) { throw new UnsupportedOperationException(); }
	public static float getBrightness(float ambientLight, int lightLevel) { throw new UnsupportedOperationException(); }
	public static int pack(int block, int sky) { throw new UnsupportedOperationException(); }
	public static int getBlockLightCoordinates(int light) { throw new UnsupportedOperationException(); }
	public static int getSkyLightCoordinates(int light) { throw new UnsupportedOperationException(); }
	public static int applyEmission(int light, int lightEmission) { throw new UnsupportedOperationException(); }
	public LightmapTextureManager() {}
}
