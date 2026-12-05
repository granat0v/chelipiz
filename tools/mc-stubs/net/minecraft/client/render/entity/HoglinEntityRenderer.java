package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.HoglinEntityRenderState;
import net.minecraft.entity.mob.HoglinEntity;
import net.minecraft.util.Identifier;

public class HoglinEntityRenderer extends AbstractHoglinEntityRenderer<HoglinEntity> {
	private static Identifier TEXTURE;
	public HoglinEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(HoglinEntityRenderState hoglinEntityRenderState) { throw new UnsupportedOperationException(); }
	public void updateRenderState(HoglinEntity hoglinEntity, HoglinEntityRenderState hoglinEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected boolean isShaking(HoglinEntityRenderState hoglinEntityRenderState) { throw new UnsupportedOperationException(); }
	public HoglinEntityRenderer() {}
}
