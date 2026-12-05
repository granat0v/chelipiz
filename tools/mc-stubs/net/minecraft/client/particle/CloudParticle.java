package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class CloudParticle extends BillboardParticle {
	private SpriteProvider spriteProvider;
	public CloudParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class CloudFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public CloudFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public CloudFactory() {}
	}
	public static class SneezeFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public SneezeFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public SneezeFactory() {}
	}
	public CloudParticle() {}
}
