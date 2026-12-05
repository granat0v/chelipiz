package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.HoglinEntityModel;
import net.minecraft.client.render.entity.state.HoglinEntityRenderState;
import net.minecraft.entity.mob.Hoglin;
import net.minecraft.entity.mob.MobEntity;

public abstract class AbstractHoglinEntityRenderer<T> extends AgeableMobEntityRenderer<T, HoglinEntityRenderState, HoglinEntityModel> {
	public AbstractHoglinEntityRenderer(EntityRendererFactory.Context context, EntityModelLayer layer, EntityModelLayer babyLayer, float scale) { throw new UnsupportedOperationException(); }
	public HoglinEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T mobEntity, HoglinEntityRenderState hoglinEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public AbstractHoglinEntityRenderer() {}
}
