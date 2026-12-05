package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.Submittable;

public class NoRenderParticleRenderer extends ParticleRenderer<NoRenderParticle> {
	private static Submittable EMPTY;
	public NoRenderParticleRenderer(ParticleManager particleManager) { throw new UnsupportedOperationException(); }
	public Submittable render(Frustum frustum, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	public NoRenderParticleRenderer() {}
}
