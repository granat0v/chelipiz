package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class DamageParticle extends BillboardParticle {
	private static float VELOCITY_SCALE;
	private static float IMPULSE_SCALE;
	private static float SCALE_FACTOR;
	private static float GREEN_DECAY;
	private static float BLUE_DECAY;
	private static float SIZE_RAMP_FACTOR;
	public DamageParticle(ClientWorld world, double x, double y, double z, double impulseX, double impulseY, double impulseZ, Sprite sprite) { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public static class DefaultFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DefaultFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DefaultFactory() {}
	}
	public static class EnchantedHitFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public EnchantedHitFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public EnchantedHitFactory() {}
	}
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public DamageParticle() {}
}
