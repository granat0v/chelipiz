package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class EmotionParticle extends BillboardParticle {
	public EmotionParticle(ClientWorld clientWorld, double d, double e, double f, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public static class AngryVillagerFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public AngryVillagerFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public AngryVillagerFactory() {}
	}
	public static class HeartFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public HeartFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public HeartFactory() {}
	}
	public EmotionParticle() {}
}
