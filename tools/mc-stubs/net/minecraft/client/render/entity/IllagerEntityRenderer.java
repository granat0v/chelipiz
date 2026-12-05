package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.model.IllagerEntityModel;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.entity.state.IllagerEntityRenderState;
import net.minecraft.entity.mob.IllagerEntity;
import net.minecraft.item.CrossbowItem;

public abstract class IllagerEntityRenderer<T, S> extends MobEntityRenderer<T, S, IllagerEntityModel<S>> {
	public IllagerEntityRenderer(EntityRendererFactory.Context ctx, IllagerEntityModel<S> model, float shadowRadius) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T illagerEntity, S illagerEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public IllagerEntityRenderer() {}
}
