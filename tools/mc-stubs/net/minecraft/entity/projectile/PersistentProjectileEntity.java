package net.minecraft.entity.projectile;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.OminousItemSpawnerEntity;
import net.minecraft.entity.ProjectileDeflection;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Unit;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public abstract class PersistentProjectileEntity extends ProjectileEntity {
	private static double DEFAULT_DAMAGE;
	private static int SHAKE_TICKS_ON_HIT;
	private static float DRAG_IN_WATER;
	private static float DRAG_IN_AIR;
	private static int MAX_LIFE_TICKS;
	private static int PIERCE_INITIAL_CAPACITY;
	private static float CRITICAL_PARTICLE_STEP;
	private static float BLOCK_EMBED_OFFSET;
	private static float FALL_VELOCITY_FACTOR;
	private static float SPACE_EMPTY_CHECK_EXPAND;
	private static double SLOW_VELOCITY_THRESHOLD;
	private static float FIRE_DURATION_ON_HIT;
	private static float SOUND_PITCH_BASE;
	private static float SOUND_PITCH_RANGE;
	private static int CRITICAL_FLAG;
	private static int NO_CLIP_FLAG;
	private static TrackedData<Byte> PROJECTILE_FLAGS;
	private static TrackedData<Byte> PIERCE_LEVEL;
	private static TrackedData<Boolean> IN_GROUND;
	private BlockState inBlockState;
	protected int inGroundTime;
	public PickupPermission pickupType;
	public int shake;
	private int life;
	private double damage;
	private SoundEvent sound;
	private IntOpenHashSet piercedEntities;
	private List<Entity> piercingKilledEntities;
	private ItemStack stack;
	private ItemStack weapon;
	public PersistentProjectileEntity(EntityType<? extends PersistentProjectileEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public PersistentProjectileEntity(EntityType<? extends PersistentProjectileEntity> type, double x, double y, double z, World world, ItemStack stack, ItemStack weapon) { throw new UnsupportedOperationException(); }
	public PersistentProjectileEntity(EntityType<? extends PersistentProjectileEntity> type, LivingEntity owner, World world, ItemStack stack, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	public void setSound(SoundEvent sound) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void setVelocity(double x, double y, double z, float power, float uncertainty) { throw new UnsupportedOperationException(); }
	public void setVelocityClient(Vec3d clientVelocity) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void applyCollision(BlockHitResult blockHit) { throw new UnsupportedOperationException(); }
	private ProjectileDeflection hitOrDeflect(Collection<EntityHitResult> hitResults) { throw new UnsupportedOperationException(); }
	private void applyDrag(float drag) { throw new UnsupportedOperationException(); }
	private void spawnBubbleParticles(Vec3d pos) { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	private boolean shouldFall() { throw new UnsupportedOperationException(); }
	private void fall() { throw new UnsupportedOperationException(); }
	protected boolean isInGround() { throw new UnsupportedOperationException(); }
	protected void setInGround(boolean inGround) { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	public void move(MovementType type, Vec3d movement) { throw new UnsupportedOperationException(); }
	protected void age() { throw new UnsupportedOperationException(); }
	private void clearPiercingStatus() { throw new UnsupportedOperationException(); }
	public void onBroken(Item item) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnCollision(boolean drag) { throw new UnsupportedOperationException(); }
	public void addVelocity(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void knockback(LivingEntity target, DamageSource source) { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHitEnchantmentEffects(ServerWorld world, BlockHitResult blockHit, ItemStack weaponStack) { throw new UnsupportedOperationException(); }
	public ItemStack getWeaponStack() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHitSound() { throw new UnsupportedOperationException(); }
	protected final SoundEvent getSound() { throw new UnsupportedOperationException(); }
	protected void onHit(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected EntityHitResult getEntityCollision(Vec3d currentPosition, Vec3d nextPosition) { throw new UnsupportedOperationException(); }
	protected Collection<EntityHitResult> collectPiercingCollisions(Vec3d from, Vec3d to) { throw new UnsupportedOperationException(); }
	protected boolean canHit(Entity entity) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void setOwner(Entity owner) { throw new UnsupportedOperationException(); }
	public void onPlayerCollision(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected boolean tryPickup(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected ItemStack asItemStack() { throw new UnsupportedOperationException(); }
	protected abstract ItemStack getDefaultItemStack();
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public ItemStack getItemStack() { throw new UnsupportedOperationException(); }
	public void setDamage(double damage) { throw new UnsupportedOperationException(); }
	public boolean isAttackable() { throw new UnsupportedOperationException(); }
	public void setCritical(boolean critical) { throw new UnsupportedOperationException(); }
	private void setPierceLevel(byte level) { throw new UnsupportedOperationException(); }
	private void setProjectileFlag(int index, boolean flag) { throw new UnsupportedOperationException(); }
	protected void setStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isCritical() { throw new UnsupportedOperationException(); }
	public byte getPierceLevel() { throw new UnsupportedOperationException(); }
	public void applyDamageModifier(float damageModifier) { throw new UnsupportedOperationException(); }
	protected float getDragInWater() { throw new UnsupportedOperationException(); }
	public void setNoClip(boolean noClip) { throw new UnsupportedOperationException(); }
	public boolean isNoClip() { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	protected boolean deflectsAgainstWorldBorder() { throw new UnsupportedOperationException(); }
	public enum PickupPermission {
		DISALLOWED, ALLOWED, CREATIVE_ONLY;
		public static Codec<PickupPermission> CODEC;
		public static PickupPermission fromOrdinal(int ordinal) { throw new UnsupportedOperationException(); }
	}
	public PersistentProjectileEntity() {}
}
