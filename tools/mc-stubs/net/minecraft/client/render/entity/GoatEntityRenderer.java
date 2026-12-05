package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.GoatEntityModel;
import net.minecraft.client.render.entity.state.GoatEntityRenderState;
import net.minecraft.entity.passive.GoatEntity;
import net.minecraft.util.Identifier;

public class GoatEntityRenderer extends AgeableMobEntityRenderer<GoatEntity, GoatEntityRenderState, GoatEntityModel> {
	private static Identifier TEXTURE;
	public GoatEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(GoatEntityRenderState goatEntityRenderState) { throw new UnsupportedOperationException(); }
	public GoatEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(GoatEntity goatEntity, GoatEntityRenderState goatEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public GoatEntityRenderer() {}
}
