package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public abstract class EnergySwirlOverlayFeatureRenderer<S, M> extends FeatureRenderer<S, M> {
	public EnergySwirlOverlayFeatureRenderer(FeatureRendererContext<S, M> featureRendererContext) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, S state, float limbAngle, float limbDistance) { throw new UnsupportedOperationException(); }
	protected abstract boolean shouldRender(S state);
	protected abstract float getEnergySwirlX(float partialAge);
	protected abstract Identifier getEnergySwirlTexture();
	protected abstract M getEnergySwirlModel();
	public EnergySwirlOverlayFeatureRenderer() {}
}
