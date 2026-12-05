package net.minecraft.client.util.tracy;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.jtracy.TracyClient;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import java.util.OptionalInt;

public class TracyFrameCapturer implements AutoCloseable {
	private static int MAX_WIDTH;
	private static int MAX_HEIGHT;
	private static int ALIGNMENT_FACTOR;
	private static int BYTES_PER_PIXEL;
	private int framebufferWidth;
	private int framebufferHeight;
	private int width;
	private int height;
	private GpuTexture texture;
	private GpuTextureView textureView;
	private GpuBuffer buffer;
	private int offset;
	private boolean captured;
	private Status status;
	public TracyFrameCapturer() { throw new UnsupportedOperationException(); }
	private void resize(int newFramebufferWidth, int newFramebufferHeight) { throw new UnsupportedOperationException(); }
	public void capture(Framebuffer framebuffer) { throw new UnsupportedOperationException(); }
	public void upload() { throw new UnsupportedOperationException(); }
	public void markFrame() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	enum Status {
		WAITING_FOR_CAPTURE, WAITING_FOR_COPY, WAITING_FOR_UPLOAD;
	}
}
