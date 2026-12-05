package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.random.Random;

public class DustPlumeParticle extends AscendingParticle {
	private static int BASE_COLOR;
	private static float GRAVITY_DECAY;
	private static float VELOCITY_DECAY;
	public DustPlumeParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, float scaleMultiplier, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public DustPlumeParticle() {}
}
