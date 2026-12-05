package net.minecraft.entity;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.UUID;

public class ItemEntity extends Entity implements Ownable {
	private static TrackedData<ItemStack> STACK;
	private static float ITEM_VERTICAL_OFFSET;
	public static float ITEM_EYE_HEIGHT;
	private static int DESPAWN_AGE;
	private static int CANNOT_PICK_UP_DELAY;
	private static int NEVER_DESPAWN_AGE;
	private static int DEFAULT_HEALTH;
	private static int ALMOST_DESPAWN_AGE;
	private int itemAge;
	private int pickupDelay;
	private int health;
	private LazyEntityReference<Entity> thrower;
	private UUID owner;
	public float uniqueOffset;
	public ItemEntity(EntityType<? extends ItemEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ItemEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemEntity(World world, double x, double y, double z, ItemStack stack, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public boolean occludeVibrationSignals() { throw new UnsupportedOperationException(); }
	public Entity getOwner() { throw new UnsupportedOperationException(); }
	public void copyFrom(Entity original) { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BlockPos getVelocityAffectingPos() { throw new UnsupportedOperationException(); }
	private void applyWaterBuoyancy() { throw new UnsupportedOperationException(); }
	private void applyLavaBuoyancy() { throw new UnsupportedOperationException(); }
	private void applyBuoyancy(double horizontalMultiplier) { throw new UnsupportedOperationException(); }
	private void tryMerge() { throw new UnsupportedOperationException(); }
	private boolean canMerge() { throw new UnsupportedOperationException(); }
	private void tryMerge(ItemEntity other) { throw new UnsupportedOperationException(); }
	public static boolean canMerge(ItemStack stack1, ItemStack stack2) { throw new UnsupportedOperationException(); }
	public static ItemStack merge(ItemStack stack1, ItemStack stack2, int maxCount) { throw new UnsupportedOperationException(); }
	private static void merge(ItemEntity targetEntity, ItemStack stack1, ItemStack stack2) { throw new UnsupportedOperationException(); }
	private static void merge(ItemEntity targetEntity, ItemStack targetStack, ItemEntity sourceEntity, ItemStack sourceStack) { throw new UnsupportedOperationException(); }
	public boolean isFireImmune() { throw new UnsupportedOperationException(); }
	protected boolean shouldPlayBurnSoundInLava() { throw new UnsupportedOperationException(); }
	public final boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean isImmuneToExplosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void onPlayerCollision(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public boolean isAttackable() { throw new UnsupportedOperationException(); }
	public Entity teleportTo(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	public void setStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public void setOwner(UUID owner) { throw new UnsupportedOperationException(); }
	public void setThrower(Entity thrower) { throw new UnsupportedOperationException(); }
	public int getItemAge() { throw new UnsupportedOperationException(); }
	public void setToDefaultPickupDelay() { throw new UnsupportedOperationException(); }
	public void resetPickupDelay() { throw new UnsupportedOperationException(); }
	public void setPickupDelayInfinite() { throw new UnsupportedOperationException(); }
	public void setPickupDelay(int pickupDelay) { throw new UnsupportedOperationException(); }
	public boolean cannotPickup() { throw new UnsupportedOperationException(); }
	public void setNeverDespawn() { throw new UnsupportedOperationException(); }
	public void setCovetedItem() { throw new UnsupportedOperationException(); }
	public void setDespawnImmediately() { throw new UnsupportedOperationException(); }
	public static float getRotation(float age, float uniqueOffset) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	public float getBodyYaw() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public ItemEntity() {}
}
