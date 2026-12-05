package net.minecraft.client.texture;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import it.unimi.dsi.fastutil.ints.Int2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.IntIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.BufferManager;
import org.jspecify.annotations.Nullable;

public class GlTextureView extends GpuTextureView {
	private static int UNINITIALIZED;
	private boolean closed;
	private int framebufferId;
	private int depthGlId;
	private Int2IntMap depthTexToFramebufferIdCache;
	public GlTextureView(GlTexture texture, int baseMipLevel, int mipLevels) { throw new UnsupportedOperationException(); }
	public boolean isClosed() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public int getOrCreateFramebuffer(BufferManager bufferManager, GpuTexture depthTexture) { throw new UnsupportedOperationException(); }
	private int createFramebuffer(BufferManager bufferManager, int depthGlId) { throw new UnsupportedOperationException(); }
	public GlTexture texture() { throw new UnsupportedOperationException(); }
	public GlTextureView() {}
}
