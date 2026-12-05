package net.minecraft.entity.projectile;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ProjectileDeflection;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;

public class TridentEntity extends PersistentProjectileEntity {
	private static float BASE_DAMAGE;
	private static float RETURN_VELOCITY_FACTOR;
	private static float RETURN_Y_STEP_FACTOR;
	private static float RETURN_SPEED_PER_LOYALTY;
	private static float RETURN_VELOCITY_DAMPING_X;
	private static float RETURN_VELOCITY_DAMPING_Y;
	private static float RETURN_VELOCITY_DAMPING_Z;
	private static int GROUND_TIME_BEFORE_RETURN;
	private static double NON_PLAYER_PICKUP_DISTANCE;
	private static int MAX_LOYALTY_BYTE;
	private static TrackedData<Byte> LOYALTY;
	private static TrackedData<Boolean> ENCHANTED;
	private static float DRAG_IN_WATER;
	private boolean dealtDamage;
	public int returnTimer;
	public TridentEntity(EntityType<? extends TridentEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public TridentEntity(World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	public TridentEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean isOwnerAlive() { throw new UnsupportedOperationException(); }
	public boolean isEnchanted() { throw new UnsupportedOperationException(); }
	protected EntityHitResult getEntityCollision(Vec3d currentPosition, Vec3d nextPosition) { throw new UnsupportedOperationException(); }
	protected Collection<EntityHitResult> collectPiercingCollisions(Vec3d from, Vec3d to) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHitEnchantmentEffects(ServerWorld world, BlockHitResult blockHit, ItemStack weaponStack) { throw new UnsupportedOperationException(); }
	public ItemStack getWeaponStack() { throw new UnsupportedOperationException(); }
	protected boolean tryPickup(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected ItemStack getDefaultItemStack() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHitSound() { throw new UnsupportedOperationException(); }
	public void onPlayerCollision(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	private byte getLoyaltyLevel(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void age() { throw new UnsupportedOperationException(); }
	protected float getDragInWater() { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double cameraX, double cameraY, double cameraZ) { throw new UnsupportedOperationException(); }
	public TridentEntity() {}
}
