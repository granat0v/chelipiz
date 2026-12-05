package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;

public abstract class AnimatedParticle extends BillboardParticle {
	protected SpriteProvider spriteProvider;
	private float targetRed;
	private float targetGreen;
	private float targetBlue;
	private boolean changesColor;
	public AnimatedParticle(ClientWorld world, double x, double y, double z, SpriteProvider spriteProvider, float upwardsAcceleration) { throw new UnsupportedOperationException(); }
	public void setColor(int rgbHex) { throw new UnsupportedOperationException(); }
	public void setTargetColor(int rgbHex) { throw new UnsupportedOperationException(); }
	public BillboardParticle.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public AnimatedParticle() {}
}
