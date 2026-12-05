package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;

public class RotatingCubeMapRenderer {
	public static Identifier OVERLAY_TEXTURE;
	private MinecraftClient client;
	private CubeMapRenderer cubeMap;
	private float pitch;
	public RotatingCubeMapRenderer(CubeMapRenderer cubeMap) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int width, int height, boolean rotate) { throw new UnsupportedOperationException(); }
	private static float wrapOnce(float a, float b) { throw new UnsupportedOperationException(); }
	public void registerTextures(TextureManager textureManager) { throw new UnsupportedOperationException(); }
	public RotatingCubeMapRenderer() {}
}
