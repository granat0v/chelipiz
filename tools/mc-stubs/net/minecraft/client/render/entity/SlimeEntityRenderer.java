package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.SlimeOverlayFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SlimeEntityModel;
import net.minecraft.client.render.entity.state.SlimeEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class SlimeEntityRenderer extends MobEntityRenderer<SlimeEntity, SlimeEntityRenderState, SlimeEntityModel> {
	public static Identifier TEXTURE;
	public SlimeEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(SlimeEntityRenderState slimeEntityRenderState) { throw new UnsupportedOperationException(); }
	protected void scale(SlimeEntityRenderState slimeEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SlimeEntityRenderState slimeEntityRenderState) { throw new UnsupportedOperationException(); }
	public SlimeEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(SlimeEntity slimeEntity, SlimeEntityRenderState slimeEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public SlimeEntityRenderer() {}
}
