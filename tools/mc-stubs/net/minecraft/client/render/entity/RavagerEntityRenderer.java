package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.RavagerEntityModel;
import net.minecraft.client.render.entity.state.RavagerEntityRenderState;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.util.Identifier;

public class RavagerEntityRenderer extends MobEntityRenderer<RavagerEntity, RavagerEntityRenderState, RavagerEntityModel> {
	private static Identifier TEXTURE;
	public RavagerEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(RavagerEntityRenderState ravagerEntityRenderState) { throw new UnsupportedOperationException(); }
	public RavagerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(RavagerEntity ravagerEntity, RavagerEntityRenderState ravagerEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public RavagerEntityRenderer() {}
}
