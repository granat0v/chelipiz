package net.minecraft.client.font;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Identifier;

public record TextRenderLayerSet(RenderLayer normal, RenderLayer seeThrough, RenderLayer polygonOffset, RenderPipeline guiPipeline) {
	public static TextRenderLayerSet ofIntensity(Identifier textureId) { throw new UnsupportedOperationException(); }
	public static TextRenderLayerSet of(Identifier textureId) { throw new UnsupportedOperationException(); }
	public RenderLayer getRenderLayer(TextRenderer.TextLayerType layerType) { throw new UnsupportedOperationException(); }
}
