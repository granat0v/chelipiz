package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.HappyGhastRopesFeatureRenderer;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.HappyGhastEntityModel;
import net.minecraft.client.render.entity.model.HappyGhastHarnessEntityModel;
import net.minecraft.client.render.entity.state.HappyGhastEntityRenderState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.HappyGhastEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;

public class HappyGhastEntityRenderer extends AgeableMobEntityRenderer<HappyGhastEntity, HappyGhastEntityRenderState, HappyGhastEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier BABY_TEXTURE;
	private static Identifier ROPES_TEXTURE;
	public HappyGhastEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(HappyGhastEntityRenderState happyGhastEntityRenderState) { throw new UnsupportedOperationException(); }
	public HappyGhastEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	protected Box getBoundingBox(HappyGhastEntity happyGhastEntity) { throw new UnsupportedOperationException(); }
	public void updateRenderState(HappyGhastEntity happyGhastEntity, HappyGhastEntityRenderState happyGhastEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public HappyGhastEntityRenderer() {}
}
