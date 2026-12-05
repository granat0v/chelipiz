package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class BlockLeakParticle extends BillboardParticle {
	private static float OBSIDIAN_TEAR_BRIGHTNESS;
	private static int OBSIDIAN_TEAR_BRIGHTNESS_PACKED;
	private static float VELOCITY_DAMPING;
	private static float GRAVITY;
	private Fluid fluid;
	protected boolean obsidianTear;
	public BlockLeakParticle(ClientWorld world, double x, double y, double z, Fluid fluid, Sprite sprite) { throw new UnsupportedOperationException(); }
	protected Fluid getFluid() { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void updateAge() { throw new UnsupportedOperationException(); }
	protected void updateVelocity() { throw new UnsupportedOperationException(); }
	static class ContinuousFalling extends BlockLeakParticle.Falling {
		protected ParticleEffect nextParticle;
		public ContinuousFalling(ClientWorld world, double x, double y, double z, Fluid fluid, ParticleEffect nextParticle, Sprite sprite) { throw new UnsupportedOperationException(); }
		protected void updateVelocity() { throw new UnsupportedOperationException(); }
		public ContinuousFalling() {}
	}
	static class Dripping extends BlockLeakParticle {
		private static int MAX_AGE;
		private static float VELOCITY_SCALE;
		private ParticleEffect nextParticle;
		public Dripping(ClientWorld world, double x, double y, double z, Fluid fluid, ParticleEffect nextParticle, Sprite sprite) { throw new UnsupportedOperationException(); }
		protected void updateAge() { throw new UnsupportedOperationException(); }
		protected void updateVelocity() { throw new UnsupportedOperationException(); }
		public Dripping() {}
	}
	static class DrippingLava extends BlockLeakParticle.Dripping {
		private static int BASE_AGE;
		public DrippingLava(ClientWorld world, double x, double y, double z, Fluid fluid, ParticleEffect nextParticle, Sprite sprite) { throw new UnsupportedOperationException(); }
		protected void updateAge() { throw new UnsupportedOperationException(); }
		public DrippingLava() {}
	}
	static class Falling extends BlockLeakParticle {
		public Falling(ClientWorld world, double x, double y, double z, Fluid fluid, Sprite sprite) { throw new UnsupportedOperationException(); }
		protected void updateVelocity() { throw new UnsupportedOperationException(); }
		public Falling() {}
	}
	static class DripstoneLavaDrip extends BlockLeakParticle.ContinuousFalling {
		public DripstoneLavaDrip(ClientWorld world, double x, double y, double z, Fluid fluid, ParticleEffect nextParticle, Sprite sprite) { throw new UnsupportedOperationException(); }
		protected void updateVelocity() { throw new UnsupportedOperationException(); }
		public DripstoneLavaDrip() {}
	}
	static class FallingHoney extends BlockLeakParticle.ContinuousFalling {
		public FallingHoney(ClientWorld world, double x, double y, double z, Fluid fluid, ParticleEffect nextParticle, Sprite sprite) { throw new UnsupportedOperationException(); }
		protected void updateVelocity() { throw new UnsupportedOperationException(); }
		public FallingHoney() {}
	}
	static class Landing extends BlockLeakParticle {
		public Landing(ClientWorld world, double x, double y, double z, Fluid fluid, Sprite sprite) { throw new UnsupportedOperationException(); }
		public Landing() {}
	}
	public static class DrippingDripstoneLavaFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DrippingDripstoneLavaFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DrippingDripstoneLavaFactory() {}
	}
	public static class DrippingDripstoneWaterFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DrippingDripstoneWaterFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DrippingDripstoneWaterFactory() {}
	}
	public static class DrippingHoneyFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DrippingHoneyFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DrippingHoneyFactory() {}
	}
	public static class DrippingLavaFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DrippingLavaFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DrippingLavaFactory() {}
	}
	public static class DrippingObsidianTearFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DrippingObsidianTearFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DrippingObsidianTearFactory() {}
	}
	public static class DrippingWaterFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public DrippingWaterFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public DrippingWaterFactory() {}
	}
	public static class FallingDripstoneLavaFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingDripstoneLavaFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingDripstoneLavaFactory() {}
	}
	public static class FallingDripstoneWaterFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingDripstoneWaterFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingDripstoneWaterFactory() {}
	}
	public static class FallingHoneyFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingHoneyFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingHoneyFactory() {}
	}
	public static class FallingLavaFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingLavaFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingLavaFactory() {}
	}
	public static class FallingNectarFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingNectarFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingNectarFactory() {}
	}
	public static class FallingObsidianTearFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingObsidianTearFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingObsidianTearFactory() {}
	}
	public static class FallingSporeBlossomFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingSporeBlossomFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingSporeBlossomFactory() {}
	}
	public static class FallingWaterFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public FallingWaterFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public FallingWaterFactory() {}
	}
	public static class LandingHoneyFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public LandingHoneyFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public LandingHoneyFactory() {}
	}
	public static class LandingLavaFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public LandingLavaFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public LandingLavaFactory() {}
	}
	public static class LandingObsidianTearFactory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public LandingObsidianTearFactory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public LandingObsidianTearFactory() {}
	}
	public BlockLeakParticle() {}
}
