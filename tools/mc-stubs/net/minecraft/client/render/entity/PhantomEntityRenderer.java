package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.PhantomEyesFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PhantomEntityModel;
import net.minecraft.client.render.entity.state.PhantomEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.PhantomEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class PhantomEntityRenderer extends MobEntityRenderer<PhantomEntity, PhantomEntityRenderState, PhantomEntityModel> {
	private static Identifier TEXTURE;
	public PhantomEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(PhantomEntityRenderState phantomEntityRenderState) { throw new UnsupportedOperationException(); }
	public PhantomEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(PhantomEntity phantomEntity, PhantomEntityRenderState phantomEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected void scale(PhantomEntityRenderState phantomEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(PhantomEntityRenderState phantomEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public PhantomEntityRenderer() {}
}
