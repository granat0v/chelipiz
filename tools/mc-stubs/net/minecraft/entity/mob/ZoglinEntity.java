package net.minecraft.entity.mob;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class ZoglinEntity extends HostileEntity implements Hoglin {
	private static TrackedData<Boolean> BABY;
	private static int ADULT_MELEE_ATTACK_COOLDOWN;
	private static int BABY_MELEE_ATTACK_COOLDOWN;
	private static int ATTACK_MOVEMENT_COOLDOWN;
	private static int ATTACK_TARGET_DURATION;
	private static int DEFAULT_ATTACK_KNOCKBACK;
	private static int DEFAULT_ATTACK_DAMAGE;
	private static float DEFAULT_KNOCKBACK_RESISTANCE;
	private static float DEFAULT_MOVEMENT_SPEED;
	private static float BABY_MOVEMENT_SPEED;
	private static float BABY_ATTACK_DAMAGE;
	private static float BABY_SPAWN_CHANCE;
	private static byte ATTACK_STATUS;
	private int movementCooldownTicks;
	protected static ImmutableList<? extends SensorType<? extends Sensor<? super ZoglinEntity>>> USED_SENSORS;
	protected static ImmutableList<? extends MemoryModuleType<?>> USED_MEMORY_MODULES;
	public ZoglinEntity(EntityType<? extends ZoglinEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<ZoglinEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static void addCoreTasks(Brain<ZoglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleTasks(Brain<ZoglinEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightTasks(Brain<ZoglinEntity> brain) { throw new UnsupportedOperationException(); }
	public Optional<? extends LivingEntity> getHoglinTarget(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean shouldAttack(ServerWorld world, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createZoglinAttributes() { throw new UnsupportedOperationException(); }
	public boolean isAdult() { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	protected void knockback(LivingEntity target) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private void setAttackTarget(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public Brain<ZoglinEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected void tickBrain() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void setBaby(boolean baby) { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public int getMovementCooldownTicks() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void playAngrySound() { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public ZoglinEntity() {}
}
