package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.Atlases;
import net.minecraft.util.math.random.Random;

public class CrackParticle extends BillboardParticle {
	private static float UV_GRID_SIZE;
	private float sampleU;
	private float sampleV;
	private BillboardParticle.RenderType renderType;
	public CrackParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Sprite sprite) { throw new UnsupportedOperationException(); }
	public CrackParticle(ClientWorld world, double x, double y, double z, Sprite sprite) { throw new UnsupportedOperationException(); }
	protected float getMinU() { throw new UnsupportedOperationException(); }
	protected float getMaxU() { throw new UnsupportedOperationException(); }
	protected float getMinV() { throw new UnsupportedOperationException(); }
	protected float getMaxV() { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public abstract static class Factory<T> implements ParticleFactory<T> {
		private ItemRenderState itemRenderState;
		protected Sprite getSprite(ItemStack stack, ClientWorld world, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class CobwebFactory extends CrackParticle.Factory<SimpleParticleType> {
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class ItemFactory extends CrackParticle.Factory<ItemStackParticleEffect> {
		public Particle createParticle(ItemStackParticleEffect effect, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class SlimeballFactory extends CrackParticle.Factory<SimpleParticleType> {
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class SnowballFactory extends CrackParticle.Factory<SimpleParticleType> {
		public Particle createParticle(SimpleParticleType type, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Random random) { throw new UnsupportedOperationException(); }
	}
	public CrackParticle() {}
}
