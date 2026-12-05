package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.IllagerEntityModel;
import net.minecraft.client.render.entity.state.IllagerEntityRenderState;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.util.Identifier;

public class PillagerEntityRenderer extends IllagerEntityRenderer<PillagerEntity, IllagerEntityRenderState> {
	private static Identifier TEXTURE;
	public PillagerEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(IllagerEntityRenderState illagerEntityRenderState) { throw new UnsupportedOperationException(); }
	public IllagerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public PillagerEntityRenderer() {}
}
