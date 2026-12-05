package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class ExplosionEmitterParticle extends NoRenderParticle {
	private static int MAX_AGE;
	private static int PARTICLES_PER_TICK;
	private static double SPREAD_RADIUS;
	public ExplosionEmitterParticle(ClientWorld world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public ExplosionEmitterParticle() {}
}
