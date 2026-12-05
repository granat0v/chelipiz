package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class WaterBubbleParticle extends BillboardParticle {
	private static float BOUNDING_BOX_SPACING;
	private static float SCALE_BASE;
	private static float SCALE_VARIANCE;
	private static float VELOCITY_SCALE;
	private static float VELOCITY_JITTER;
	private static float VELOCITY_JITTER_RANGE;
	private static double BUOYANCY;
	private static float DRAG;
	private static float BASE_LIFETIME;
	private static float LIFETIME_VARIANCE;
	private static float LIFETIME_BASE;
	public WaterBubbleParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Sprite sprite) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public WaterBubbleParticle() {}
}
