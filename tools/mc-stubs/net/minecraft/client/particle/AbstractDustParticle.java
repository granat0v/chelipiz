package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.AbstractDustParticleEffect;
import net.minecraft.util.math.MathHelper;

public class AbstractDustParticle<T> extends BillboardParticle {
	private SpriteProvider spriteProvider;
	public AbstractDustParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, T parameters, SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	protected float darken(float colorComponent, float multiplier) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public AbstractDustParticle() {}
}
