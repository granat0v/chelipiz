package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class SuspendParticle extends BillboardParticle {
	private static float VELOCITY_DAMPING;
	public SuspendParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void move(double dx, double dy, double dz) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class DolphinFactory implements ParticleFactory<SimpleParticleType> {
		private static float DOLPHIN_RED;
		private static float DOLPHIN_GREEN;
		private static float DOLPHIN_BLUE;
		private SpriteProvider spriteProvider;
		public DolphinFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DolphinFactory() {}
	}
	public static class EggCrackFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public EggCrackFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public EggCrackFactory() {}
	}
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private static int MIN_LIFETIME;
		private static int LIFETIME_VARIANCE;
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public static class HappyVillagerFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public HappyVillagerFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public HappyVillagerFactory() {}
	}
	public static class MyceliumFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public MyceliumFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public MyceliumFactory() {}
	}
	public SuspendParticle() {}
}
