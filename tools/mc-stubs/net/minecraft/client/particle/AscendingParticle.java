package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;

public abstract class AscendingParticle extends BillboardParticle {
	private SpriteProvider spriteProvider;
	public AscendingParticle(ClientWorld world, double x, double y, double z, float randomVelocityXMultiplier, float randomVelocityYMultiplier, float randomVelocityZMultiplier, double velocityX, double velocityY, double velocityZ, float scaleMultiplier, SpriteProvider spriteProvider, float colorMultiplier, int baseMaxAge, float gravityStrength, boolean collidesWithWorld) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public AscendingParticle() {}
}
