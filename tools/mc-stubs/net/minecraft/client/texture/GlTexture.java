package net.minecraft.client.texture;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import it.unimi.dsi.fastutil.ints.Int2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.BufferManager;
import org.jspecify.annotations.Nullable;

public class GlTexture extends GpuTexture {
	private static int UNINITIALIZED;
	public int glId;
	private int framebufferId;
	private int depthGlId;
	private Int2IntMap depthTexToFramebufferIdCache;
	protected boolean closed;
	private int refCount;
	public GlTexture(int usage, String label, TextureFormat format, int width, int height, int depthOrLayers, int mipLevels, int glId) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void free() { throw new UnsupportedOperationException(); }
	public boolean isClosed() { throw new UnsupportedOperationException(); }
	public int getOrCreateFramebuffer(BufferManager bufferManager, GpuTexture depthTexture) { throw new UnsupportedOperationException(); }
	private int createFramebuffer(BufferManager bufferManager, int depthGlId) { throw new UnsupportedOperationException(); }
	public int getGlId() { throw new UnsupportedOperationException(); }
	public void incrementRefCount() { throw new UnsupportedOperationException(); }
	public void decrementRefCount() { throw new UnsupportedOperationException(); }
	public GlTexture() {}
}
