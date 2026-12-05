package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.ModelWithHat;
import net.minecraft.client.render.entity.state.ItemHolderEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class VillagerHeldItemFeatureRenderer<S, M> extends FeatureRenderer<S, M> {
	public VillagerHeldItemFeatureRenderer(FeatureRendererContext<S, M> context) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, S itemHolderEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	protected void applyTransforms(S state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public VillagerHeldItemFeatureRenderer() {}
}
