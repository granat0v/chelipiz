package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.random.Random;

public class SquidInkParticle extends AnimatedParticle {
	private static float VELOCITY_MULTIPLIER;
	private static float INITIAL_SCALE;
	private static float LIFETIME_SCALE;
	private static double AIR_GRAVITY;
	public SquidInkParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, int color, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private static int BLACK_COLOR;
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public static class GlowSquidInkFactory implements ParticleFactory<SimpleParticleType> {
		private static float GLOW_ALPHA;
		private static float GLOW_RED;
		private static float GLOW_GREEN;
		private static float GLOW_BLUE;
		private SpriteProvider spriteProvider;
		public GlowSquidInkFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public GlowSquidInkFactory() {}
	}
	public SquidInkParticle() {}
}
