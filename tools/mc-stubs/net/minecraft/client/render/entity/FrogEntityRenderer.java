package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.FrogEntityModel;
import net.minecraft.client.render.entity.state.FrogEntityRenderState;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.util.Identifier;

public class FrogEntityRenderer extends MobEntityRenderer<FrogEntity, FrogEntityRenderState, FrogEntityModel> {
	public FrogEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(FrogEntityRenderState frogEntityRenderState) { throw new UnsupportedOperationException(); }
	public FrogEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(FrogEntity frogEntity, FrogEntityRenderState frogEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public FrogEntityRenderer() {}
}
