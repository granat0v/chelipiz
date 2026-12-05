package net.minecraft.entity.projectile.thrown;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public abstract class ThrownEntity extends ProjectileEntity {
	private static float MIN_RENDER_DISTANCE_SQUARED;
	private static float DRAG_IN_WATER;
	private static float DRAG_IN_AIR;
	private static float BUBBLE_PARTICLE_OFFSET;
	private static int BUBBLE_PARTICLE_COUNT;
	private static double RENDER_DISTANCE_BASE;
	private static double RENDER_DISTANCE_MULTIPLIER;
	public ThrownEntity(EntityType<? extends ThrownEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ThrownEntity(EntityType<? extends ThrownEntity> type, double x, double y, double z, World world) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public boolean canUsePortals(boolean allowVehicles) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void applyDrag() { throw new UnsupportedOperationException(); }
	private void tickInitialBubbleColumnCollision() { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public ThrownEntity() {}
}
