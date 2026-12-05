package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.BatEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.BatEntityRenderState;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.util.Identifier;

public class BatEntityRenderer extends MobEntityRenderer<BatEntity, BatEntityRenderState, BatEntityModel> {
	private static Identifier TEXTURE;
	public BatEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(BatEntityRenderState batEntityRenderState) { throw new UnsupportedOperationException(); }
	public BatEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(BatEntity batEntity, BatEntityRenderState batEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public BatEntityRenderer() {}
}
