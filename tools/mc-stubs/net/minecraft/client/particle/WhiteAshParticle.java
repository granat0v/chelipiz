package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.random.Random;

public class WhiteAshParticle extends AscendingParticle {
	private static int ASH_COLOR;
	private static float HORIZONTAL_SPREAD;
	private static float VERTICAL_SPREAD;
	private static float SLOW_FACTOR;
	private static int MAX_AGE;
	public WhiteAshParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, float scaleMultiplier, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private static double DRIFT_SCALE;
		private static double DRIFT_VERTICAL_SCALE;
		private static double DRIFT_FACTOR;
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public WhiteAshParticle() {}
}
