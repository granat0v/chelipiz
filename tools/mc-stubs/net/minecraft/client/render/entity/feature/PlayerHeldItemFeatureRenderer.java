package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.ModelWithArms;
import net.minecraft.client.render.entity.model.ModelWithHead;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;

public class PlayerHeldItemFeatureRenderer<S, M> extends HeldItemFeatureRenderer<S, M> {
	private static float HEAD_YAW;
	private static float HEAD_ROLL;
	public PlayerHeldItemFeatureRenderer(FeatureRendererContext<S, M> featureRendererContext) { throw new UnsupportedOperationException(); }
	protected void renderItem(S playerEntityRenderState, ItemRenderState itemRenderState, ItemStack itemStack, Arm arm, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i) { throw new UnsupportedOperationException(); }
	private void renderSpyglass(S playerEntityRenderState, Arm arm, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light) { throw new UnsupportedOperationException(); }
	public PlayerHeldItemFeatureRenderer() {}
}
