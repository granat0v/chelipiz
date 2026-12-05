package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class WaterSplashParticle extends RainSplashParticle {
	public WaterSplashParticle(ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Sprite sprite) { throw new UnsupportedOperationException(); }
	public static class SplashFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public SplashFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public SplashFactory() {}
	}
	public WaterSplashParticle() {}
}
