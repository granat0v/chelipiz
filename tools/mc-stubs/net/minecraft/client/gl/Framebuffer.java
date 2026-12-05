package net.minecraft.client.gl;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.OptionalInt;

public abstract class Framebuffer {
	private static int index;
	public int textureWidth;
	public int textureHeight;
	public boolean useDepthAttachment;
	protected String name;
	protected GpuTexture colorAttachment;
	protected GpuTextureView colorAttachmentView;
	protected GpuTexture depthAttachment;
	protected GpuTextureView depthAttachmentView;
	public Framebuffer(String name, boolean useDepthAttachment) { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	public void delete() { throw new UnsupportedOperationException(); }
	public void copyDepthFrom(Framebuffer source) { throw new UnsupportedOperationException(); }
	public void initFbo(int width, int height) { throw new UnsupportedOperationException(); }
	public void blitToScreen() { throw new UnsupportedOperationException(); }
	public void drawBlit(GpuTextureView texture) { throw new UnsupportedOperationException(); }
	public GpuTexture getColorAttachment() { throw new UnsupportedOperationException(); }
	public GpuTextureView getColorAttachmentView() { throw new UnsupportedOperationException(); }
	public GpuTexture getDepthAttachment() { throw new UnsupportedOperationException(); }
	public GpuTextureView getDepthAttachmentView() { throw new UnsupportedOperationException(); }
	public Framebuffer() {}
}
