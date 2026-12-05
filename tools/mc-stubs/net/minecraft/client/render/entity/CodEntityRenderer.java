package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.CodEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.CodEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class CodEntityRenderer extends MobEntityRenderer<CodEntity, LivingEntityRenderState, CodEntityModel> {
	private static Identifier TEXTURE;
	public CodEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(LivingEntityRenderState state) { throw new UnsupportedOperationException(); }
	public LivingEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	protected void setupTransforms(LivingEntityRenderState state, MatrixStack matrices, float bodyYaw, float baseHeight) { throw new UnsupportedOperationException(); }
	public CodEntityRenderer() {}
}
