package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class NoteParticle extends BillboardParticle {
	private static float COLOR_AMPLITUDE;
	private static float COLOR_OFFSET;
	private static float GREEN_PHASE_SHIFT;
	private static float BLUE_PHASE_SHIFT;
	private static float SCALE_MULTIPLIER;
	private static int LIFETIME;
	public NoteParticle(ClientWorld world, double x, double y, double z, double pitch, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double pitch, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public NoteParticle() {}
}
