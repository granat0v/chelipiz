package com.mojang.blaze3d.textures;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;

public abstract class GpuTextureView implements AutoCloseable {
	private GpuTexture texture;
	private int baseMipLevel;
	private int mipLevels;
	public GpuTextureView(GpuTexture texture, int baseMipLevel, int mipLevels) { throw new UnsupportedOperationException(); }
	public abstract void close();
	public GpuTexture texture() { throw new UnsupportedOperationException(); }
	public int baseMipLevel() { throw new UnsupportedOperationException(); }
	public int mipLevels() { throw new UnsupportedOperationException(); }
	public int getWidth(int mipLevel) { throw new UnsupportedOperationException(); }
	public int getHeight(int mipLevel) { throw new UnsupportedOperationException(); }
	public abstract boolean isClosed();
	public GpuTextureView() {}
}
