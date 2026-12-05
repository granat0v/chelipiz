package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.HoglinEntityRenderState;
import net.minecraft.entity.mob.ZoglinEntity;
import net.minecraft.util.Identifier;

public class ZoglinEntityRenderer extends AbstractHoglinEntityRenderer<ZoglinEntity> {
	private static Identifier TEXTURE;
	public ZoglinEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(HoglinEntityRenderState hoglinEntityRenderState) { throw new UnsupportedOperationException(); }
	public ZoglinEntityRenderer() {}
}
