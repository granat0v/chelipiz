package net.minecraft.entity.projectile;

import com.google.common.base.MoreObjects;
import com.google.common.collect.Lists;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Uuids;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class ShulkerBulletEntity extends ProjectileEntity {
	private static double MOVEMENT_SPEED;
	private static double VELOCITY_CORRECTION_FACTOR;
	private static double VELOCITY_ACCELERATION_FACTOR;
	private static double VELOCITY_MAX;
	private static float ENTITY_HIT_DAMAGE;
	private static int LEVITATION_DURATION_TICKS;
	private static int STEP_COUNT_BASE;
	private static int STEP_COUNT_RANDOM_RANGE;
	private static int STEP_COUNT_RANDOM_MULTIPLIER;
	private static int RANDOM_DIRECTION_ATTEMPTS;
	private static double DEFAULT_TARGET_HEIGHT_FACTOR;
	private static double EXPLOSION_PARTICLE_SPREAD;
	private static int EXPLOSION_PARTICLE_COUNT;
	private static int CRIT_PARTICLE_COUNT;
	private static double CRIT_PARTICLE_SPREAD;
	private static double TARGET_PROXIMITY_THRESHOLD;
	private static float RENDER_DISTANCE_SQUARED;
	private LazyEntityReference<Entity> target;
	private Direction direction;
	private int stepCount;
	private double targetX;
	private double targetY;
	private double targetZ;
	public ShulkerBulletEntity(EntityType<? extends ShulkerBulletEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ShulkerBulletEntity(World world, LivingEntity owner, Entity target, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	private void changeTargetDirection(Direction.Axis axis, Entity target) { throw new UnsupportedOperationException(); }
	public void checkDespawn() { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected boolean shouldTickBlockCollision() { throw new UnsupportedOperationException(); }
	protected boolean canHit(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean isOnFire() { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public float getBrightnessAtEyes() { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	private void destroy() { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public ShulkerBulletEntity() {}
}
