package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DustColorTransitionParticleEffect;
import net.minecraft.util.math.random.Random;
import org.joml.Vector3f;

public class DustColorTransitionParticle extends AbstractDustParticle<DustColorTransitionParticleEffect> {
	private Vector3f startColor;
	private Vector3f endColor;
	public DustColorTransitionParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, DustColorTransitionParticleEffect parameters, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	private Vector3f darken(Vector3f color, float multiplier) { throw new UnsupportedOperationException(); }
	private void updateColor(float tickProgress) { throw new UnsupportedOperationException(); }
	public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<DustColorTransitionParticleEffect> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(DustColorTransitionParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public DustColorTransitionParticle() {}
}
