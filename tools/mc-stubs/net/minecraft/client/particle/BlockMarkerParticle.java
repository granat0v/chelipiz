package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.util.math.random.Random;

public class BlockMarkerParticle extends BillboardParticle {
	private static int MAX_AGE;
	private static float FIXED_SIZE;
	private BillboardParticle.RenderType renderType;
	public BlockMarkerParticle(ClientWorld world, double x, double y, double z, BlockState state) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public static class Factory implements ParticleFactory<BlockStateParticleEffect> {
		public Particle createParticle(BlockStateParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public BlockMarkerParticle() {}
}
