package com.mojang.blaze3d.textures;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;

public enum TextureFormat {
	RGBA8, RED8, RED8I, DEPTH32;
	TextureFormat() {}
	private int pixelSize;
	TextureFormat(int pixelSize) { throw new UnsupportedOperationException(); }
	public int pixelSize() { throw new UnsupportedOperationException(); }
	public boolean hasColorAspect() { throw new UnsupportedOperationException(); }
	public boolean hasDepthAspect() { throw new UnsupportedOperationException(); }
}
