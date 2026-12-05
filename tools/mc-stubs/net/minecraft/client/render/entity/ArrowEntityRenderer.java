package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.ArrowEntityRenderState;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.util.Identifier;

public class ArrowEntityRenderer extends ProjectileEntityRenderer<ArrowEntity, ArrowEntityRenderState> {
	public static Identifier TEXTURE;
	public static Identifier TIPPED_TEXTURE;
	public ArrowEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected Identifier getTexture(ArrowEntityRenderState arrowEntityRenderState) { throw new UnsupportedOperationException(); }
	public ArrowEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ArrowEntity arrowEntity, ArrowEntityRenderState arrowEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public ArrowEntityRenderer() {}
}
