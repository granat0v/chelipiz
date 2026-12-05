package net.minecraft.client.gui.render.state;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public record TiledTexturedQuadGuiElementRenderState(RenderPipeline pipeline, TextureSetup textureSetup, Matrix3x2f pose, int tileWidth, int tileHeight, int x0, int y0, int x1, int y1, float u0, float u1, float v0, float v1, int color, ScreenRect scissorArea, ScreenRect bounds) implements SimpleGuiElementRenderState {
	public void setupVertices(VertexConsumer vertices) { throw new UnsupportedOperationException(); }
	private static ScreenRect createBounds(int x0, int y0, int x1, int y1, Matrix3x2f pose, ScreenRect scissorArea) { throw new UnsupportedOperationException(); }
}
