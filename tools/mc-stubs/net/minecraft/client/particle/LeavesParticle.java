package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.util.math.random.Random;

public class LeavesParticle extends BillboardParticle {
	private static float SPEED_SCALE;
	private static int MAX_AGE;
	private static int MAX_AGE_TICKS;
	private float angularVelocity;
	private float angularAcceleration;
	private float windAmplitude;
	private boolean windOscillationEnabled;
	private boolean driftEnabled;
	private double driftX;
	private double driftZ;
	private double oscillationFrequency;
	public LeavesParticle(ClientWorld world, double x, double y, double z, Sprite sprite, float gravity, float f, boolean bl, boolean bl2, float size, float initialYVelocity) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class CherryLeavesFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public CherryLeavesFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public CherryLeavesFactory() {}
	}
	public static class PaleOakLeavesFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public PaleOakLeavesFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public PaleOakLeavesFactory() {}
	}
	public static class TintedLeavesFactory implements ParticleFactory<TintedParticleEffect> {
		private SpriteProvider spriteProvider;
		public TintedLeavesFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(TintedParticleEffect tintedParticleEffect, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public TintedLeavesFactory() {}
	}
	public LeavesParticle() {}
}
