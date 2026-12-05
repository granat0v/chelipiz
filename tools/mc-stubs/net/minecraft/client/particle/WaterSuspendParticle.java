package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticleGroup;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import java.util.Optional;

public class WaterSuspendParticle extends BillboardParticle {
	public WaterSuspendParticle(ClientWorld clientWorld, double d, double e, double f, Sprite sprite) { throw new UnsupportedOperationException(); }
	public WaterSuspendParticle(ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public static class CrimsonSporeFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public CrimsonSporeFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public CrimsonSporeFactory() {}
	}
	public static class SporeBlossomAirFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public SporeBlossomAirFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public SporeBlossomAirFactory() {}
	}
	public static class UnderwaterFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public UnderwaterFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public UnderwaterFactory() {}
	}
	public static class WarpedSporeFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public WarpedSporeFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public WarpedSporeFactory() {}
	}
	public WaterSuspendParticle() {}
}
