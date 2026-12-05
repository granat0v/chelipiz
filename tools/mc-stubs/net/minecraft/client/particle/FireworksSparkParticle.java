package net.minecraft.client.particle;

import it.unimi.dsi.fastutil.ints.IntList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class FireworksSparkParticle {
	static class Explosion extends AnimatedParticle {
		private static int BASE_MAX_AGE;
		private static int MAX_AGE_VARIANCE;
		private static float SCALE_FACTOR;
		private boolean trail;
		private boolean flicker;
		private ParticleManager particleManager;
		private float targetRed;
		private float targetGreen;
		private float targetBlue;
		private boolean hasFadeColor;
		public Explosion(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, ParticleManager particleManager, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public void setTrail(boolean trail) { throw new UnsupportedOperationException(); }
		public void setFlicker(boolean flicker) { throw new UnsupportedOperationException(); }
		public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public Explosion() {}
	}
	public static class ExplosionFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public ExplosionFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public ExplosionFactory() {}
	}
	public static class FireworkParticle extends NoRenderParticle {
		private static double[][] CREEPER_PATTERN;
		private static double[][] STAR_PATTERN;
		private static double FAR_DISTANCE_SQUARED;
		private static int LARGE_EXPLOSION_THRESHOLD;
		private static int BURST_PARTICLE_COUNT;
		private int age;
		private ParticleManager particleManager;
		private List<FireworkExplosionComponent> explosions;
		private boolean flicker;
		public FireworkParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, ParticleManager particleManager, List<FireworkExplosionComponent> fireworkExplosions) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private void playExplosionSound() { throw new UnsupportedOperationException(); }
		private void playTwinkleSound() { throw new UnsupportedOperationException(); }
		private void triggerExplosion(int explosionIndex) { throw new UnsupportedOperationException(); }
		private boolean isFar() { throw new UnsupportedOperationException(); }
		private void addExplosionParticle(double x, double y, double z, double velocityX, double velocityY, double velocityZ, IntList colors, IntList targetColors, boolean trail, boolean flicker) { throw new UnsupportedOperationException(); }
		private void explodeBall(double size, int amount, IntList colors, IntList targetColors, boolean trail, boolean flicker) { throw new UnsupportedOperationException(); }
		private void explodeStar(double size, double[][] pattern, IntList colors, IntList targetColors, boolean trail, boolean flicker, boolean keepShape) { throw new UnsupportedOperationException(); }
		private void explodeBurst(IntList colors, IntList targetColors, boolean trail, boolean flicker) { throw new UnsupportedOperationException(); }
		public FireworkParticle() {}
	}
	public static class Flash extends BillboardParticle {
		private static int MAX_AGE;
		private static float ALPHA_DECAY;
		private static float SIZE_SCALE;
		public Flash(ClientWorld world, double x, double y, double z, Sprite sprite) { throw new UnsupportedOperationException(); }
		public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
		public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
		public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
		public Flash() {}
	}
	public static class FlashFactory implements ParticleFactory<TintedParticleEffect> {
		private SpriteProvider spriteProvider;
		public FlashFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(TintedParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FlashFactory() {}
	}
}
