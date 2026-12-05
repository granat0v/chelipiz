package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.EffectParticleEffect;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class SpellParticle extends BillboardParticle {
	private static Random RANDOM;
	private SpriteProvider spriteProvider;
	private float defaultAlpha;
	public SpellParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void setAlpha(float alpha) { throw new UnsupportedOperationException(); }
	private boolean isInvisible() { throw new UnsupportedOperationException(); }
	public static class DefaultFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DefaultFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public DefaultFactory() {}
	}
	public static class EntityFactory implements ParticleFactory<TintedParticleEffect> {
		private SpriteProvider spriteProvider;
		public EntityFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(TintedParticleEffect tintedParticleEffect, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public EntityFactory() {}
	}
	public static class InstantFactory implements ParticleFactory<EffectParticleEffect> {
		private SpriteProvider spriteProvider;
		public InstantFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(EffectParticleEffect effectParticleEffect, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public InstantFactory() {}
	}
	public static class WitchFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public WitchFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public WitchFactory() {}
	}
	public SpellParticle() {}
}
