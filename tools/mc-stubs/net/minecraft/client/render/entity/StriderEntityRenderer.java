package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.StriderEntityModel;
import net.minecraft.client.render.entity.state.StriderEntityRenderState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.StriderEntity;
import net.minecraft.util.Identifier;

public class StriderEntityRenderer extends AgeableMobEntityRenderer<StriderEntity, StriderEntityRenderState, StriderEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier COLD_TEXTURE;
	private static float BABY_SHADOW_RADIUS_SCALE;
	public StriderEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(StriderEntityRenderState striderEntityRenderState) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(StriderEntityRenderState striderEntityRenderState) { throw new UnsupportedOperationException(); }
	public StriderEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(StriderEntity striderEntity, StriderEntityRenderState striderEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected boolean isShaking(StriderEntityRenderState striderEntityRenderState) { throw new UnsupportedOperationException(); }
	public StriderEntityRenderer() {}
}
