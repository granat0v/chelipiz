package net.minecraft.entity.projectile;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public abstract class ExplosiveProjectileEntity extends ProjectileEntity {
	public static double DEFAULT_ACCELERATION_POWER;
	public static double DEFLECTION_POWER_FACTOR;
	private static float BUBBLE_PARTICLE_OFFSET;
	private static int BUBBLE_PARTICLE_COUNT;
	public double accelerationPower;
	public ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> type, double x, double y, double z, World world) { throw new UnsupportedOperationException(); }
	public ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> type, double x, double y, double z, Vec3d velocity, World world) { throw new UnsupportedOperationException(); }
	public ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> type, LivingEntity owner, Vec3d velocity, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	protected RaycastContext.ShapeType getRaycastShapeType() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void applyDrag() { throw new UnsupportedOperationException(); }
	private void addParticles() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected boolean canHit(Entity entity) { throw new UnsupportedOperationException(); }
	protected boolean isBurning() { throw new UnsupportedOperationException(); }
	protected ParticleEffect getParticleType() { throw new UnsupportedOperationException(); }
	protected float getDrag() { throw new UnsupportedOperationException(); }
	protected float getDragInWater() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public float getBrightnessAtEyes() { throw new UnsupportedOperationException(); }
	private void setVelocityWithAcceleration(Vec3d velocity, double accelerationPower) { throw new UnsupportedOperationException(); }
	protected void onDeflected(boolean fromAttack) { throw new UnsupportedOperationException(); }
	public ExplosiveProjectileEntity() {}
}
