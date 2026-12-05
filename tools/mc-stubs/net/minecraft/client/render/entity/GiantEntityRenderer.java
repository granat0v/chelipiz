package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.render.entity.model.GiantEntityModel;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;
import net.minecraft.entity.mob.GiantEntity;
import net.minecraft.util.Identifier;

public class GiantEntityRenderer extends MobEntityRenderer<GiantEntity, ZombieEntityRenderState, BipedEntityModel<ZombieEntityRenderState>> {
	private static Identifier TEXTURE;
	public GiantEntityRenderer(EntityRendererFactory.Context ctx, float scale) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(ZombieEntityRenderState zombieEntityRenderState) { throw new UnsupportedOperationException(); }
	public ZombieEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(GiantEntity giantEntity, ZombieEntityRenderState zombieEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public GiantEntityRenderer() {}
}
