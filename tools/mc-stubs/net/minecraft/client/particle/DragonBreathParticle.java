package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DragonBreathParticleEffect;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class DragonBreathParticle extends BillboardParticle {
	private static float MIN_RED;
	private static float MAX_RED;
	private static float MIN_BLUE;
	private static float MAX_BLUE;
	private static float SCALE_FACTOR;
	private static float SIZE_RAMP_FACTOR;
	private static double GROUND_RISE_SPEED;
	private static float HORIZONTAL_SPREAD;
	private boolean reachedGround;
	private SpriteProvider spriteProvider;
	public DragonBreathParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<DragonBreathParticleEffect> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(DragonBreathParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public DragonBreathParticle() {}
}
