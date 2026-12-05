package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class ConnectionParticle extends BillboardParticle {
	private double startX;
	private double startY;
	private double startZ;
	private boolean fullBrightness;
	private Particle.DynamicAlpha dynamicAlpha;
	public ConnectionParticle(ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Sprite sprite) { throw new UnsupportedOperationException(); }
	public ConnectionParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, boolean fullBrightness, Particle.DynamicAlpha dynamicAlpha, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void move(double dx, double dy, double dz) { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	public static class EnchantFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public EnchantFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public EnchantFactory() {}
	}
	public static class NautilusFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public NautilusFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public NautilusFactory() {}
	}
	public static class VaultConnectionFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public VaultConnectionFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) { throw new UnsupportedOperationException(); }
		public VaultConnectionFactory() {}
	}
	public ConnectionParticle() {}
}
