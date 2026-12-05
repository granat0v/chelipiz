package net.minecraft.client.render.fog;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;
import java.nio.ByteBuffer;
import java.util.List;

public class FogRenderer implements AutoCloseable {
	public static int FOG_UBO_SIZE;
	private static List<FogModifier> FOG_MODIFIERS;
	private static boolean fogEnabled;
	private GpuBuffer emptyBuffer;
	private MappableRingBuffer fogBuffer;
	public FogRenderer() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void rotate() { throw new UnsupportedOperationException(); }
	public GpuBufferSlice getFogBuffer(FogRenderer.FogType fogType) { throw new UnsupportedOperationException(); }
	public Vector4f applyFog(Camera camera, int viewDistance, RenderTickCounter renderTickCounter, float skyDarkness, ClientWorld clientWorld) { throw new UnsupportedOperationException(); }
	public static boolean toggleFog() { throw new UnsupportedOperationException(); }
	private Vector4f getFogColor(Camera camera, float tickProgress, ClientWorld world, int viewDistance, float skyDarkness) { throw new UnsupportedOperationException(); }
	private CameraSubmersionType getCameraSubmersionType(Camera camera) { throw new UnsupportedOperationException(); }
	private void applyFog(ByteBuffer buffer, int bufPos, Vector4f fogColor, float environmentalStart, float environmentalEnd, float renderDistanceStart, float renderDistanceEnd, float skyEnd, float cloudEnd) { throw new UnsupportedOperationException(); }
	public enum FogType {
		NONE, WORLD;
	}
}
