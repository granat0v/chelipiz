package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.opengl.GlStateManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public class GlGpuFence implements GpuFence {
	private static int GL_SYNC_GPU_COMMANDS_COMPLETE;
	private static int GL_TIMEOUT_EXPIRED;
	private static int GL_WAIT_FAILED;
	private long handle;
	public void close() { throw new UnsupportedOperationException(); }
	public boolean awaitCompletion(long timeoutNanos) { throw new UnsupportedOperationException(); }
}
