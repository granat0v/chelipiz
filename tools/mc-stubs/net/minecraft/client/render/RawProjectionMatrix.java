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

public class RawProjectionMatrix implements AutoCloseable {
	private GpuBuffer buffer;
	private GpuBufferSlice slice;
	public RawProjectionMatrix(String name) { throw new UnsupportedOperationException(); }
	public GpuBufferSlice set(Matrix4f projectionMatrix) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public RawProjectionMatrix() {}
}
