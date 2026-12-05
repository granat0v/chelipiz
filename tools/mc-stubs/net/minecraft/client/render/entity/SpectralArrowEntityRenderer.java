package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.ProjectileEntityRenderState;
import net.minecraft.entity.projectile.SpectralArrowEntity;
import net.minecraft.util.Identifier;

public class SpectralArrowEntityRenderer extends ProjectileEntityRenderer<SpectralArrowEntity, ProjectileEntityRenderState> {
	public static Identifier TEXTURE;
	public SpectralArrowEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected Identifier getTexture(ProjectileEntityRenderState state) { throw new UnsupportedOperationException(); }
	public ProjectileEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public SpectralArrowEntityRenderer() {}
}
