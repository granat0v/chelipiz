package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import java.util.function.Function;

public class EmissiveFeatureRenderer<S, M> extends FeatureRenderer<S, M> {
	private Function<S, Identifier> textureFunction;
	private EmissiveFeatureRenderer.AnimationAlphaAdjuster<S> animationAlphaAdjuster;
	private M model;
	private Function<Identifier, RenderLayer> renderLayerFunction;
	private boolean ignoresInvisibility;
	public EmissiveFeatureRenderer(FeatureRendererContext<S, M> context, Function<S, Identifier> textureFunction, EmissiveFeatureRenderer.AnimationAlphaAdjuster<S> animationAlphaAdjuster, M model, Function<Identifier, RenderLayer> renderLayerFunction, boolean ignoresInvisibility) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, S livingEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	public interface AnimationAlphaAdjuster<S> {
		float apply(S state, float tickProgress);
	}
	public EmissiveFeatureRenderer() {}
}
