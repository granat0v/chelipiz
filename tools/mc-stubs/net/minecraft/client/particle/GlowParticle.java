package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class GlowParticle extends BillboardParticle {
	private SpriteProvider spriteProvider;
	public GlowParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class ElectricSparkFactory implements ParticleFactory<SimpleParticleType> {
		private static double velocityMultiplier;
		private SpriteProvider spriteProvider;
		public ElectricSparkFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public ElectricSparkFactory() {}
	}
	public static class GlowFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public GlowFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public GlowFactory() {}
	}
	public static class ScrapeFactory implements ParticleFactory<SimpleParticleType> {
		private static double velocityMultiplier;
		private SpriteProvider spriteProvider;
		public ScrapeFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public ScrapeFactory() {}
	}
	public static class WaxOffFactory implements ParticleFactory<SimpleParticleType> {
		private static double velocityMultiplier;
		private SpriteProvider spriteProvider;
		public WaxOffFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public WaxOffFactory() {}
	}
	public static class WaxOnFactory implements ParticleFactory<SimpleParticleType> {
		private static double velocityMultiplier;
		private SpriteProvider spriteProvider;
		public WaxOnFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public WaxOnFactory() {}
	}
	public GlowParticle() {}
}
