package com.mojang.blaze3d.textures;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public abstract class GpuTexture implements AutoCloseable {
	public static int USAGE_COPY_DST;
	public static int USAGE_COPY_SRC;
	public static int USAGE_TEXTURE_BINDING;
	public static int USAGE_RENDER_ATTACHMENT;
	public static int USAGE_CUBEMAP_COMPATIBLE;
	private TextureFormat format;
	private int width;
	private int height;
	private int depthOrLayers;
	private int mipLevels;
	private int usage;
	private String label;
	public GpuTexture(int usage, String label, TextureFormat format, int width, int height, int depthOrLayers, int mipLevels) { throw new UnsupportedOperationException(); }
	public int getWidth(int mipLevel) { throw new UnsupportedOperationException(); }
	public int getHeight(int mipLevel) { throw new UnsupportedOperationException(); }
	public int getDepthOrLayers() { throw new UnsupportedOperationException(); }
	public int getMipLevels() { throw new UnsupportedOperationException(); }
	public TextureFormat getFormat() { throw new UnsupportedOperationException(); }
	public int usage() { throw new UnsupportedOperationException(); }
	public String getLabel() { throw new UnsupportedOperationException(); }
	public abstract void close();
	public abstract boolean isClosed();
	public @interface Usage {
	}
	public GpuTexture() {}
}
