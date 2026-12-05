package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class GustEmitterParticle extends NoRenderParticle {
	private double deviation;
	private int interval;
	public GustEmitterParticle(ClientWorld world, double x, double y, double z, double deviation, int maxAge, int interval) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private double deviation;
		private int maxAge;
		private int interval;
		public Factory(double deviation, int maxAge, int interval) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public GustEmitterParticle() {}
}
