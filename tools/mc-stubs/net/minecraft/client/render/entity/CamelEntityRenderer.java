package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.CamelEntityModel;
import net.minecraft.client.render.entity.model.CamelSaddleEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.CamelEntityRenderState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.CamelEntity;
import net.minecraft.util.Identifier;

public class CamelEntityRenderer extends AgeableMobEntityRenderer<CamelEntity, CamelEntityRenderState, CamelEntityModel> {
	private static Identifier TEXTURE;
	public CamelEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected SaddleFeatureRenderer<CamelEntityRenderState, CamelEntityModel, CamelSaddleEntityModel> createSaddleFeatureRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(CamelEntityRenderState camelEntityRenderState) { throw new UnsupportedOperationException(); }
	public CamelEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(CamelEntity camelEntity, CamelEntityRenderState camelEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public CamelEntityRenderer() {}
}
