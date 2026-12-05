package net.minecraft.client.gui.render.state;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public record TexturedQuadGuiElementRenderState(RenderPipeline pipeline, TextureSetup textureSetup, Matrix3x2f pose, int x1, int y1, int x2, int y2, float u1, float u2, float v1, float v2, int color, ScreenRect scissorArea, ScreenRect bounds) implements SimpleGuiElementRenderState {
	public void setupVertices(VertexConsumer vertices) { throw new UnsupportedOperationException(); }
	private static ScreenRect createBounds(int x1, int y1, int x2, int y2, Matrix3x2f pose, ScreenRect scissorArea) { throw new UnsupportedOperationException(); }
}
