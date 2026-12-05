package net.minecraft.client.texture;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.GpuSampler;
import org.jspecify.annotations.Nullable;

public abstract class AbstractTexture implements AutoCloseable {
	protected GpuTexture glTexture;
	protected GpuTextureView glTextureView;
	protected GpuSampler sampler;
	public void close() { throw new UnsupportedOperationException(); }
	public GpuTexture getGlTexture() { throw new UnsupportedOperationException(); }
	public GpuTextureView getGlTextureView() { throw new UnsupportedOperationException(); }
	public GpuSampler getSampler() { throw new UnsupportedOperationException(); }
}
