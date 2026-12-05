package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public abstract class FeatureRenderer<S, M> {
	private FeatureRendererContext<S, M> context;
	public FeatureRenderer(FeatureRendererContext<S, M> context) { throw new UnsupportedOperationException(); }
	protected static <S extends LivingEntityRenderState>void render(Model<? super S> model, Identifier texture, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, S state, int color, int i) { throw new UnsupportedOperationException(); }
	protected static <S extends LivingEntityRenderState>void renderModel(Model<? super S> model, Identifier identifier, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, S state, int color, int i) { throw new UnsupportedOperationException(); }
	public M getContextModel() { throw new UnsupportedOperationException(); }
	public abstract void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, S state, float limbAngle, float limbDistance);
	public FeatureRenderer() {}
}
