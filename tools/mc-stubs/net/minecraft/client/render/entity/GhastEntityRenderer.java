package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.GhastEntityModel;
import net.minecraft.client.render.entity.state.GhastEntityRenderState;
import net.minecraft.entity.mob.GhastEntity;
import net.minecraft.util.Identifier;

public class GhastEntityRenderer extends MobEntityRenderer<GhastEntity, GhastEntityRenderState, GhastEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier SHOOTING_TEXTURE;
	public GhastEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(GhastEntityRenderState ghastEntityRenderState) { throw new UnsupportedOperationException(); }
	public GhastEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(GhastEntity ghastEntity, GhastEntityRenderState ghastEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public GhastEntityRenderer() {}
}
