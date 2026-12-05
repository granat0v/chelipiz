package net.minecraft.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.TemptGoal;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.function.DoubleSupplier;

public class ZombieHorseEntity extends AbstractHorseEntity {
	private static float SPEED_DIVISOR;
	private static double BASE_JUMP_STRENGTH;
	private static double JUMP_STRENGTH_VARIANCE;
	private static double BASE_SPEED_NUMERATOR;
	private static double SPEED_VARIANCE;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	public ZombieHorseEntity(EntityType<? extends ZombieHorseEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createZombieHorseAttributes() { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public boolean isControlledByMob() { throw new UnsupportedOperationException(); }
	protected void initAttributes(Random random) { throw new UnsupportedOperationException(); }
	private static double getBaseJumpStrength(DoubleSupplier randomSupplier) { throw new UnsupportedOperationException(); }
	private static double getBaseMovementSpeed(DoubleSupplier randomSupplier) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAngrySound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getEatSound() { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean canEat() { throw new UnsupportedOperationException(); }
	protected void initCustomGoals() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected EquipmentSlot getDaylightProtectionSlot() { throw new UnsupportedOperationException(); }
	public Vec3d[] getQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public float getRiderChargingSpeedMultiplier() { throw new UnsupportedOperationException(); }
	public ZombieHorseEntity() {}
}
