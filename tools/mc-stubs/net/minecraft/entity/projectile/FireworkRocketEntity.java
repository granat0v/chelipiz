package net.minecraft.entity.projectile;

import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.OptionalInt;

public class FireworkRocketEntity extends ProjectileEntity implements FlyingItemEntity {
	private static TrackedData<ItemStack> ITEM;
	private static TrackedData<OptionalInt> SHOOTER_ENTITY_ID;
	private static TrackedData<Boolean> SHOT_AT_ANGLE;
	private static byte EXPLODE_STATUS;
	private static byte PULL_STATUS;
	private static int LIFE_PER_FLIGHT_LEVEL;
	private static int LIFE_RANDOM_RANGE_A;
	private static int LIFE_RANDOM_RANGE_B;
	private static double HORIZONTAL_ACCELERATION;
	private static double VERTICAL_ACCELERATION;
	private static double INITIAL_VELOCITY_SPREAD;
	private static double INITIAL_VERTICAL_VELOCITY;
	private static double EXPLOSION_RADIUS;
	private static double EXPLOSION_RADIUS_SQUARED;
	private static float BASE_EXPLOSION_DAMAGE;
	private static float DAMAGE_PER_EXPLOSION;
	private static double GLIDE_BOOST_FACTOR;
	private static double GLIDE_TARGET_SPEED;
	private static double GLIDE_LERP_FACTOR;
	private static double MAX_RENDER_DISTANCE_SQUARED;
	private int life;
	private int lifeTime;
	private LivingEntity shooter;
	public FireworkRocketEntity(EntityType<? extends FireworkRocketEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntity(World world, Entity entity, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntity(World world, ItemStack stack, LivingEntity shooter) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntity(World world, ItemStack stack, double x, double y, double z, boolean shotAtAngle) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntity(World world, ItemStack stack, Entity entity, double x, double y, double z, boolean shotAtAngle) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double cameraX, double cameraY, double cameraZ) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private HitResult tickGlidingMode() { throw new UnsupportedOperationException(); }
	private HitResult tickFreeFlightMode() { throw new UnsupportedOperationException(); }
	private void playLaunchSoundOnFirstTick() { throw new UnsupportedOperationException(); }
	private void spawnTrailParticles() { throw new UnsupportedOperationException(); }
	private void explodeAndRemove(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	private boolean hasExplosionEffects() { throw new UnsupportedOperationException(); }
	private void explode(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean wasShotByEntity() { throw new UnsupportedOperationException(); }
	public boolean wasShotAtAngle() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private List<FireworkExplosionComponent> getExplosions() { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	public boolean isAttackable() { throw new UnsupportedOperationException(); }
	private static ItemStack getDefaultStack() { throw new UnsupportedOperationException(); }
	public DoubleDoubleImmutablePair getKnockback(LivingEntity target, DamageSource source) { throw new UnsupportedOperationException(); }
	public FireworkRocketEntity() {}
}
