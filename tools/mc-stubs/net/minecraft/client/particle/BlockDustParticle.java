package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class BlockDustParticle extends BillboardParticle {
	private static float BASE_COLOR;
	private static float UV_GRID_SIZE;
	private BillboardParticle.RenderType renderType;
	private BlockPos blockPos;
	private float sampleU;
	private float sampleV;
	public BlockDustParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockDustParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, BlockState state, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	protected float getMinU() { throw new UnsupportedOperationException(); }
	protected float getMaxU() { throw new UnsupportedOperationException(); }
	protected float getMinV() { throw new UnsupportedOperationException(); }
	protected float getMaxV() { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	static BlockDustParticle create(BlockStateParticleEffect parameters, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public static class CrumbleFactory implements ParticleFactory<BlockStateParticleEffect> {
		public Particle createParticle(BlockStateParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class DustPillarFactory implements ParticleFactory<BlockStateParticleEffect> {
		public Particle createParticle(BlockStateParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class Factory implements ParticleFactory<BlockStateParticleEffect> {
		public Particle createParticle(BlockStateParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public BlockDustParticle() {}
}
