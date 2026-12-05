package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.FoxHeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.FoxEntityModel;
import net.minecraft.client.render.entity.state.FoxEntityRenderState;
import net.minecraft.client.render.entity.state.ItemHolderEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.FoxEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class FoxEntityRenderer extends AgeableMobEntityRenderer<FoxEntity, FoxEntityRenderState, FoxEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier SLEEPING_TEXTURE;
	private static Identifier SNOW_TEXTURE;
	private static Identifier SLEEPING_SNOW_TEXTURE;
	public FoxEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(FoxEntityRenderState foxEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(FoxEntityRenderState foxEntityRenderState) { throw new UnsupportedOperationException(); }
	public FoxEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(FoxEntity foxEntity, FoxEntityRenderState foxEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public FoxEntityRenderer() {}
}
