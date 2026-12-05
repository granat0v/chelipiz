package net.minecraft.client.render;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.math.ColorHelper;

public class OverlayTexture implements AutoCloseable {
	private static int TEXTURE_SIZE;
	public static int NO_WHITE_U;
	public static int HURT_V;
	public static int DEFAULT_V;
	public static int DEFAULT_UV;
	private NativeImageBackedTexture texture;
	public OverlayTexture() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public static int getU(float whiteOverlayProgress) { throw new UnsupportedOperationException(); }
	public static int getV(boolean hurt) { throw new UnsupportedOperationException(); }
	public static int packUv(int u, int v) { throw new UnsupportedOperationException(); }
	public static int getUv(float whiteOverlayProgress, boolean hurt) { throw new UnsupportedOperationException(); }
	public GpuTextureView getTextureView() { throw new UnsupportedOperationException(); }
}
