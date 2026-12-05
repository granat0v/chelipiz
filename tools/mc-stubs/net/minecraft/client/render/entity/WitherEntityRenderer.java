package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.WitherArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.WitherEntityModel;
import net.minecraft.client.render.entity.state.WitherEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class WitherEntityRenderer extends MobEntityRenderer<WitherEntity, WitherEntityRenderState, WitherEntityModel> {
	private static Identifier INVULNERABLE_TEXTURE;
	private static Identifier TEXTURE;
	public WitherEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(WitherEntity witherEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(WitherEntityRenderState witherEntityRenderState) { throw new UnsupportedOperationException(); }
	public WitherEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	protected void scale(WitherEntityRenderState witherEntityRenderState, MatrixStack matrixStack) { throw new UnsupportedOperationException(); }
	public void updateRenderState(WitherEntity witherEntity, WitherEntityRenderState witherEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public WitherEntityRenderer() {}
}
