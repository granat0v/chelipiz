package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.VibrationParticleEffect;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.event.PositionSource;
import org.joml.Quaternionf;
import java.util.Optional;

public class VibrationParticle extends BillboardParticle {
	private static float PARTICLE_SCALE;
	private static int FULL_BRIGHTNESS;
	private static float WING_OSCILLATION_SPEED;
	private static float PITCH_OFFSET;
	private PositionSource vibration;
	private float targetYaw;
	private float prevYaw;
	private float targetPitch;
	private float prevPitch;
	public VibrationParticle(ClientWorld world, double x, double y, double z, PositionSource vibration, int maxAge, Sprite sprite) { throw new UnsupportedOperationException(); }
	public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<VibrationParticleEffect> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(VibrationParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public VibrationParticle() {}
}
