package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.util.math.random.Random;
import org.joml.Vector3f;

public class RedDustParticle extends AbstractDustParticle<DustParticleEffect> {
	private static float COLOR_MIN_FACTOR;
	private static float COLOR_VARIANCE;
	public RedDustParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, DustParticleEffect parameters, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<DustParticleEffect> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(DustParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public RedDustParticle() {}
}
