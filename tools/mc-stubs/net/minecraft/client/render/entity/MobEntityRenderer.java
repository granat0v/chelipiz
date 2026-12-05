package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.text.Text;

public abstract class MobEntityRenderer<T, S, M> extends LivingEntityRenderer<T, S, M> {
	public MobEntityRenderer(EntityRendererFactory.Context context, M entityModel, float f) { throw new UnsupportedOperationException(); }
	protected boolean hasLabel(T mobEntity, double d) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(S livingEntityRenderState) { throw new UnsupportedOperationException(); }
	protected static boolean nameEquals(Entity entity, String name) { throw new UnsupportedOperationException(); }
	public MobEntityRenderer() {}
}
