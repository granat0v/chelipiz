package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingHorseEntityRenderState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.AbstractHorseEntity;

public abstract class AbstractHorseEntityRenderer<T, S, M> extends AgeableMobEntityRenderer<T, S, M> {
	public AbstractHorseEntityRenderer(EntityRendererFactory.Context context, M model, M babyModel) { throw new UnsupportedOperationException(); }
	public void updateRenderState(T abstractHorseEntity, S livingHorseEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public AbstractHorseEntityRenderer() {}
}
