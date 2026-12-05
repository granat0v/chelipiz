package net.minecraft.client.gui.render.state;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextDrawable;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public record GlyphGuiElementRenderState(Matrix3x2fc pose, TextDrawable renderable, ScreenRect scissorArea) implements SimpleGuiElementRenderState {
	public void setupVertices(VertexConsumer vertices) { throw new UnsupportedOperationException(); }
	public RenderPipeline pipeline() { throw new UnsupportedOperationException(); }
	public TextureSetup textureSetup() { throw new UnsupportedOperationException(); }
	public ScreenRect bounds() { throw new UnsupportedOperationException(); }
}
