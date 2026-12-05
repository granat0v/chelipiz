package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class CampfireSmokeParticle extends BillboardParticle {
	public CampfireSmokeParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, boolean signal, Sprite sprite) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public static class CosySmokeFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public CosySmokeFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public CosySmokeFactory() {}
	}
	public static class SignalSmokeFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public SignalSmokeFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public SignalSmokeFactory() {}
	}
	public CampfireSmokeParticle() {}
}
