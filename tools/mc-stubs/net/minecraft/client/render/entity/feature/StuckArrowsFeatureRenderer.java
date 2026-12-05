package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.ArrowEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.ArrowEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.state.ProjectileEntityRenderState;

public class StuckArrowsFeatureRenderer<M> extends StuckObjectsFeatureRenderer<M, ProjectileEntityRenderState> {
	public StuckArrowsFeatureRenderer(LivingEntityRenderer<?, PlayerEntityRenderState, M> entityRenderer, EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getObjectCount(PlayerEntityRenderState playerRenderState) { throw new UnsupportedOperationException(); }
	public StuckArrowsFeatureRenderer() {}
}
