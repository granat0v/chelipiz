package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.CatCollarFeatureRenderer;
import net.minecraft.client.render.entity.model.CatEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.CatEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class CatEntityRenderer extends AgeableMobEntityRenderer<CatEntity, CatEntityRenderState, CatEntityModel> {
	public CatEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(CatEntityRenderState catEntityRenderState) { throw new UnsupportedOperationException(); }
	public CatEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(CatEntity catEntity, CatEntityRenderState catEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(CatEntityRenderState catEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public CatEntityRenderer() {}
}
