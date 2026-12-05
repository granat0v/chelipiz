package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class SnowflakeParticle extends BillboardParticle {
	private static float GRAVITY;
	private static float VELOCITY_MULTIPLIER;
	private static float VELOCITY_JITTER;
	private static float SCALE_BASE;
	private static float HORIZONTAL_DAMPING;
	private static float VERTICAL_DAMPING;
	private SpriteProvider spriteProvider;
	public SnowflakeParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private static float COLOR_RED;
		private static float COLOR_GREEN;
		private static float COLOR_BLUE;
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public SnowflakeParticle() {}
}
