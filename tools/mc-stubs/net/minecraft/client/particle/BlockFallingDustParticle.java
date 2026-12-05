package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.FallingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class BlockFallingDustParticle extends BillboardParticle {
	private static float SCALE_FACTOR;
	private static float SIZE_RAMP_FACTOR;
	private static float GRAVITY_INCREMENT;
	private static float MAX_FALL_SPEED;
	private static float ROTATION_SPEED_RANGE;
	private float rotationSpeed;
	private SpriteProvider spriteProvider;
	public BlockFallingDustParticle(ClientWorld world, double x, double y, double z, float red, float green, float blue, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<BlockStateParticleEffect> {
		private SpriteProvider spriteProvider;
		public Factory(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
		public Particle createParticle(BlockStateParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
		public Factory() {}
	}
	public BlockFallingDustParticle() {}
}
