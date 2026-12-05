package net.minecraft.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import java.nio.ByteBuffer;

public class ProjectionMatrix2 implements AutoCloseable {
	private GpuBuffer buffer;
	private GpuBufferSlice slice;
	private float nearZ;
	private float farZ;
	private boolean invertY;
	private float width;
	private float height;
	public ProjectionMatrix2(String name, float nearZ, float farZ, boolean invertY) { throw new UnsupportedOperationException(); }
	public GpuBufferSlice set(float width, float height) { throw new UnsupportedOperationException(); }
	private Matrix4f getMatrix(float width, float height) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ProjectionMatrix2() {}
}
