package net.minecraft.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.dimension.DimensionType;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;
import java.nio.ByteBuffer;

public class DiffuseLighting implements AutoCloseable {
	private static Vector3f DEFAULT_DIFFUSION_LIGHT_0;
	private static Vector3f DEFAULT_DIFFUSION_LIGHT_1;
	private static Vector3f DARKENED_DIFFUSION_LIGHT_0;
	private static Vector3f DARKENED_DIFFUSION_LIGHT_1;
	private static Vector3f INVENTORY_DIFFUSION_LIGHT_0;
	private static Vector3f INVENTORY_DIFFUSION_LIGHT_1;
	private static int GPU_BUFFER_FLAGS;
	public static int UBO_SIZE;
	private GpuBuffer buffer;
	private long roundedUboSize;
	public DiffuseLighting() { throw new UnsupportedOperationException(); }
	public void updateLevelBuffer(DimensionType.CardinalLightType cardinalLightType) { throw new UnsupportedOperationException(); }
	private void updateBuffer(DiffuseLighting.Type type, Vector3f light0, Vector3f light1) { throw new UnsupportedOperationException(); }
	public void setShaderLights(DiffuseLighting.Type type) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public enum Type {
		LEVEL, ITEMS_FLAT, ITEMS_3D, ENTITY_IN_UI, PLAYER_SKIN;
	}
}
