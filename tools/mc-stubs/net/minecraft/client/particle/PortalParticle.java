package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.random.Random;

public class PortalParticle extends BillboardParticle {
	private static float SCALE_BASE;
	private static float SCALE_VARIANCE;
	private static float SCALE_MIN;
	private static float COLOR_VARIANCE;
	private static float COLOR_MIN;
	private static float RED_FACTOR;
	private static float GREEN_FACTOR;
	private static int MIN_LIFETIME;
	private static int LIFETIME_VARIANCE;
	private static int MAX_SKY_BRIGHTNESS;
	private static float SKY_BRIGHTNESS_SCALE;
	private double startX;
	private double startY;
	private double startZ;
	public PortalParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void move(double dx, double dy, double dz) { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public PortalParticle() {}
}
