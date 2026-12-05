package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class FireflyParticle extends BillboardParticle {
	private static float FADE_OUT_THRESHOLD;
	private static float FADE_IN_THRESHOLD;
	private static float MAX_ALPHA;
	private static float MIN_ALPHA;
	private static int MIN_MAX_AGE;
	private static int MAX_MAX_AGE;
	private static float VELOCITY_CHANGE_CHANCE;
	private static float VELOCITY_RANGE;
	private static float VELOCITY_HALF;
	public FireflyParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private float normalizeAge(float age) { throw new UnsupportedOperationException(); }
	private static float computeFadeAlpha(float normalizedAge, float fadeInEnd, float fadeOutStart) { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public FireflyParticle() {}
}
