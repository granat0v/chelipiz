package net.minecraft.client.gui.render.state;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

public record ColoredQuadGuiElementRenderState(RenderPipeline pipeline, TextureSetup textureSetup, Matrix3x2fc pose, int x0, int y0, int x1, int y1, int col1, int col2, ScreenRect scissorArea, ScreenRect bounds) implements SimpleGuiElementRenderState {
	public void setupVertices(VertexConsumer vertices) { throw new UnsupportedOperationException(); }
	private static ScreenRect createBounds(int x0, int y0, int x1, int y1, Matrix3x2fc pose, ScreenRect scissorArea) { throw new UnsupportedOperationException(); }
}
