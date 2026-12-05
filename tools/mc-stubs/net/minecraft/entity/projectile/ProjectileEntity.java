package net.minecraft.entity.projectile;

import com.google.common.base.MoreObjects;
import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import net.minecraft.block.BlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public abstract class ProjectileEntity extends Entity implements Ownable {
	private static float VELOCITY_SPREAD_FACTOR;
	private static float ROTATION_LERP_FACTOR;
	private static float FULL_ROTATION;
	private static float HALF_ROTATION;
	private static double WORLD_BORDER_DEFLECT_SPEED_FACTOR;
	private static int DEFAULT_PORTAL_COOLDOWN;
	protected LazyEntityReference<Entity> owner;
	private boolean leftOwner;
	private boolean checkedForLeftOwner;
	private boolean shot;
	private Entity lastDeflectedEntity;
	public ProjectileEntity(EntityType<? extends ProjectileEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void setOwner(LazyEntityReference<Entity> owner) { throw new UnsupportedOperationException(); }
	public void setOwner(Entity owner) { throw new UnsupportedOperationException(); }
	public Entity getOwner() { throw new UnsupportedOperationException(); }
	public Entity getEffectCause() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected boolean isOwner(Entity entity) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void copyFrom(Entity original) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void tickLeftOwner() { throw new UnsupportedOperationException(); }
	private boolean hasLeftOwner() { throw new UnsupportedOperationException(); }
	public Vec3d calculateVelocity(double x, double y, double z, float power, float uncertainty) { throw new UnsupportedOperationException(); }
	public void setVelocity(double x, double y, double z, float power, float uncertainty) { throw new UnsupportedOperationException(); }
	public void setVelocity(Entity shooter, float pitch, float yaw, float roll, float speed, float divergence) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnCollision(boolean drag) { throw new UnsupportedOperationException(); }
	public static <T extends ProjectileEntity>T spawnWithVelocity(ProjectileCreator<T> creator, ServerWorld world, ItemStack projectileStack, LivingEntity shooter, float roll, float power, float divergence) { throw new UnsupportedOperationException(); }
	public static <T extends ProjectileEntity>T spawnWithVelocity(ProjectileCreator<T> creator, ServerWorld world, ItemStack projectileStack, LivingEntity shooter, double velocityX, double velocityY, double velocityZ, float power, float divergence) { throw new UnsupportedOperationException(); }
	public static <T extends ProjectileEntity>T spawnWithVelocity(T projectile, ServerWorld world, ItemStack projectileStack, double velocityX, double velocityY, double velocityZ, float power, float divergence) { throw new UnsupportedOperationException(); }
	public static <T extends ProjectileEntity>T spawn(T projectile, ServerWorld world, ItemStack projectileStack) { throw new UnsupportedOperationException(); }
	public static <T extends ProjectileEntity>T spawn(T projectile, ServerWorld world, ItemStack projectileStack, Consumer<T> beforeSpawn) { throw new UnsupportedOperationException(); }
	public void triggerProjectileSpawned(ServerWorld world, ItemStack projectileStack) { throw new UnsupportedOperationException(); }
	protected ProjectileDeflection hitOrDeflect(HitResult hitResult) { throw new UnsupportedOperationException(); }
	protected boolean deflectsAgainstWorldBorder() { throw new UnsupportedOperationException(); }
	public boolean deflect(ProjectileDeflection deflection, Entity deflector, LazyEntityReference<Entity> newOwnerRef, boolean fromAttack) { throw new UnsupportedOperationException(); }
	protected void onDeflected(boolean fromAttack) { throw new UnsupportedOperationException(); }
	protected void onBroken(Item item) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	protected boolean canHit(Entity entity) { throw new UnsupportedOperationException(); }
	protected void updateRotation() { throw new UnsupportedOperationException(); }
	protected static float updateRotation(float lastRot, float newRot) { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public boolean canModifyAt(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean canBreakBlocks(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public float getTargetingMargin() { throw new UnsupportedOperationException(); }
	public DoubleDoubleImmutablePair getKnockback(LivingEntity target, DamageSource source) { throw new UnsupportedOperationException(); }
	public int getDefaultPortalCooldown() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public interface ProjectileCreator<T> {
		T create(ServerWorld world, LivingEntity shooter, ItemStack stack);
	}
	public ProjectileEntity() {}
}
