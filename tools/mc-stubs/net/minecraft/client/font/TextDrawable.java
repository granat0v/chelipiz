package net.minecraft.client.font;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public interface TextDrawable {
	void render(Matrix4f matrix4f, VertexConsumer consumer, int light, boolean noDepth);
	RenderLayer getRenderLayer(TextRenderer.TextLayerType type);
	GpuTextureView textureView();
	RenderPipeline getPipeline();
	float getEffectiveMinX();
	float getEffectiveMinY();
	float getEffectiveMaxX();
	float getEffectiveMaxY();
	interface DrawnGlyphRect extends GlyphRect, TextDrawable {
		default float getLeft() { throw new UnsupportedOperationException(); }
		default float getTop() { throw new UnsupportedOperationException(); }
		default float getRight() { throw new UnsupportedOperationException(); }
		default float getBottom() { throw new UnsupportedOperationException(); }
	}
}
