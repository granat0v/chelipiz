package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class ItemPickupParticle extends Particle {
	protected static int TIME_TO_LIVE;
	private Entity interactingEntity;
	protected int ticksExisted;
	protected EntityRenderState renderState;
	protected double targetX;
	protected double targetY;
	protected double targetZ;
	protected double lastTargetX;
	protected double lastTargetY;
	protected double lastTargetZ;
	public ItemPickupParticle(ClientWorld world, EntityRenderState renderState, Entity entity, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ParticleTextureSheet textureSheet() { throw new UnsupportedOperationException(); }
	private void updateTargetPos() { throw new UnsupportedOperationException(); }
	private void updateLastTargetPos() { throw new UnsupportedOperationException(); }
	public ItemPickupParticle() {}
}
