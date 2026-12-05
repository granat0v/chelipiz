package net.minecraft.entity.decoration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.EulerAngle;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class ArmorStandEntity extends LivingEntity {
	public static int PUNCH_DAMAGE;
	public static EulerAngle DEFAULT_HEAD_ROTATION;
	public static EulerAngle DEFAULT_BODY_ROTATION;
	public static EulerAngle DEFAULT_LEFT_ARM_ROTATION;
	public static EulerAngle DEFAULT_RIGHT_ARM_ROTATION;
	public static EulerAngle DEFAULT_LEFT_LEG_ROTATION;
	public static EulerAngle DEFAULT_RIGHT_LEG_ROTATION;
	public static int SMALL_FLAG;
	public static int SHOW_ARMS_FLAG;
	public static int HIDE_BASE_PLATE_FLAG;
	public static int MARKER_FLAG;
	public static int DISABLE_TAKING_FLAG;
	public static int DISABLE_PUTTING_FLAG;
	public static TrackedData<Byte> ARMOR_STAND_FLAGS;
	public static TrackedData<EulerAngle> TRACKER_HEAD_ROTATION;
	public static TrackedData<EulerAngle> TRACKER_BODY_ROTATION;
	public static TrackedData<EulerAngle> TRACKER_LEFT_ARM_ROTATION;
	public static TrackedData<EulerAngle> TRACKER_RIGHT_ARM_ROTATION;
	public static TrackedData<EulerAngle> TRACKER_LEFT_LEG_ROTATION;
	public static TrackedData<EulerAngle> TRACKER_RIGHT_LEG_ROTATION;
	private static EntityDimensions MARKER_DIMENSIONS;
	private static EntityDimensions SMALL_DIMENSIONS;
	private static double FEET_SLOT_Y_MIN;
	private static double CHEST_SLOT_Y_MIN;
	private static double LEGS_SLOT_Y_MIN;
	private static double HEAD_SLOT_Y_MIN;
	private static int MAX_LIGHT_LEVEL;
	private static byte STATUS_HIT;
	private static long HIT_COOLDOWN_TICKS;
	private static Predicate<Entity> RIDEABLE_MINECART_PREDICATE;
	private boolean invisible;
	public long lastHitTime;
	private int disabledSlots;
	public ArmorStandEntity(EntityType<? extends ArmorStandEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ArmorStandEntity(World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createArmorStandAttributes() { throw new UnsupportedOperationException(); }
	public void calculateDimensions() { throw new UnsupportedOperationException(); }
	private boolean canClip() { throw new UnsupportedOperationException(); }
	public boolean canActVoluntarily() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	protected void pushAway(Entity entity) { throw new UnsupportedOperationException(); }
	protected void tickCramming() { throw new UnsupportedOperationException(); }
	public ActionResult interactAt(PlayerEntity player, Vec3d hitPos, Hand hand) { throw new UnsupportedOperationException(); }
	private EquipmentSlot getSlotFromPosition(Vec3d hitPos) { throw new UnsupportedOperationException(); }
	private boolean isSlotDisabled(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private boolean equip(PlayerEntity player, EquipmentSlot slot, ItemStack stack, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	private void spawnBreakParticles() { throw new UnsupportedOperationException(); }
	private void updateHealth(ServerWorld world, DamageSource damageSource, float amount) { throw new UnsupportedOperationException(); }
	private void breakAndDropItem(ServerWorld world, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private void onBreak(ServerWorld world, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private void playBreakSound() { throw new UnsupportedOperationException(); }
	protected void turnHead(float bodyRotation) { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public void setBodyYaw(float bodyYaw) { throw new UnsupportedOperationException(); }
	public void setHeadYaw(float headYaw) { throw new UnsupportedOperationException(); }
	protected void updatePotionVisibility() { throw new UnsupportedOperationException(); }
	public void setInvisible(boolean invisible) { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	public void kill(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean isImmuneToExplosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
	public boolean canAvoidTraps() { throw new UnsupportedOperationException(); }
	private void setSmall(boolean small) { throw new UnsupportedOperationException(); }
	public boolean isSmall() { throw new UnsupportedOperationException(); }
	public void setShowArms(boolean showArms) { throw new UnsupportedOperationException(); }
	public boolean shouldShowArms() { throw new UnsupportedOperationException(); }
	public void setHideBasePlate(boolean hideBasePlate) { throw new UnsupportedOperationException(); }
	public boolean shouldShowBasePlate() { throw new UnsupportedOperationException(); }
	private void setMarker(boolean marker) { throw new UnsupportedOperationException(); }
	public boolean isMarker() { throw new UnsupportedOperationException(); }
	private byte setBitField(byte value, int bitField, boolean set) { throw new UnsupportedOperationException(); }
	public void setHeadRotation(EulerAngle angle) { throw new UnsupportedOperationException(); }
	public void setBodyRotation(EulerAngle angle) { throw new UnsupportedOperationException(); }
	public void setLeftArmRotation(EulerAngle angle) { throw new UnsupportedOperationException(); }
	public void setRightArmRotation(EulerAngle angle) { throw new UnsupportedOperationException(); }
	public void setLeftLegRotation(EulerAngle angle) { throw new UnsupportedOperationException(); }
	public void setRightLegRotation(EulerAngle angle) { throw new UnsupportedOperationException(); }
	public EulerAngle getHeadRotation() { throw new UnsupportedOperationException(); }
	public EulerAngle getBodyRotation() { throw new UnsupportedOperationException(); }
	public EulerAngle getLeftArmRotation() { throw new UnsupportedOperationException(); }
	public EulerAngle getRightArmRotation() { throw new UnsupportedOperationException(); }
	public EulerAngle getLeftLegRotation() { throw new UnsupportedOperationException(); }
	public EulerAngle getRightLegRotation() { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public boolean handleAttack(Entity attacker) { throw new UnsupportedOperationException(); }
	public Arm getMainArm() { throw new UnsupportedOperationException(); }
	public LivingEntity.FallSounds getFallSounds() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	public boolean isAffectedBySplashPotions() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public boolean isMobOrPlayer() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	private EntityDimensions getDimensions(boolean marker) { throw new UnsupportedOperationException(); }
	public Vec3d getClientCameraPosVec(float tickProgress) { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public boolean isPartOfGame() { throw new UnsupportedOperationException(); }
	public void unpackRotation(ArmorStandEntity.PackedRotation packedRotation) { throw new UnsupportedOperationException(); }
	public ArmorStandEntity.PackedRotation packRotation() { throw new UnsupportedOperationException(); }
	public record PackedRotation(EulerAngle head, EulerAngle body, EulerAngle leftArm, EulerAngle rightArm, EulerAngle leftLeg, EulerAngle rightLeg) {
		public static ArmorStandEntity.PackedRotation DEFAULT;
		public static Codec<ArmorStandEntity.PackedRotation> CODEC;
	}
	public ArmorStandEntity() {}
}
