package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class OminousSpawningParticle extends BillboardParticle {
	private static float SCALE_BASE;
	private static float SCALE_VARIANCE;
	private static float SCALE_MIN;
	private static int MIN_LIFETIME;
	private static int LIFETIME_VARIANCE;
	private static int FULL_BRIGHTNESS;
	private double startX;
	private double startY;
	private double startZ;
	private int fromColor;
	private int toColor;
	public OminousSpawningParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, int fromColor, int toColor, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void move(double dx, double dy, double dz) { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private static int FROM_COLOR;
		private static int TO_COLOR;
		private static float MIN_SCALE;
		private static float MAX_SCALE;
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public OminousSpawningParticle() {}
}
