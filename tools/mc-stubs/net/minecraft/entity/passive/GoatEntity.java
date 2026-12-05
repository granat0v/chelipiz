package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.InstrumentTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;

public class GoatEntity extends AnimalEntity {
	public static EntityDimensions LONG_JUMPING_DIMENSIONS;
	private static int DEFAULT_ATTACK_DAMAGE;
	private static int BABY_ATTACK_DAMAGE;
	protected static ImmutableList<SensorType<? extends Sensor<? super GoatEntity>>> SENSORS;
	protected static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	public static int FALL_DAMAGE_SUBTRACTOR;
	public static double SCREAMING_CHANCE;
	public static double HORN_LOSS_CHANCE;
	private static TrackedData<Boolean> SCREAMING;
	private static TrackedData<Boolean> LEFT_HORN;
	private static TrackedData<Boolean> RIGHT_HORN;
	private static boolean DEFAULT_SCREAMING;
	private static boolean DEFAULT_LEFT_HORN;
	private static boolean DEFAULT_RIGHT_HORN;
	private boolean preparingRam;
	private int headPitch;
	public GoatEntity(EntityType<? extends GoatEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ItemStack getGoatHornStack() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<GoatEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createGoatAttributes() { throw new UnsupportedOperationException(); }
	protected void onGrowUp() { throw new UnsupportedOperationException(); }
	protected int computeFallDamage(double fallDistance, float damagePerDistance) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected SoundEvent getMilkingSound() { throw new UnsupportedOperationException(); }
	public GoatEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public Brain<GoatEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	public void setHeadYaw(float headYaw) { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean hasLeftHorn() { throw new UnsupportedOperationException(); }
	public boolean hasRightHorn() { throw new UnsupportedOperationException(); }
	public boolean dropHorn() { throw new UnsupportedOperationException(); }
	public void addHorns() { throw new UnsupportedOperationException(); }
	public void removeHorns() { throw new UnsupportedOperationException(); }
	public boolean isScreaming() { throw new UnsupportedOperationException(); }
	public void setScreaming(boolean screaming) { throw new UnsupportedOperationException(); }
	public float getHeadPitch() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends AnimalEntity> entityType, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public GoatEntity() {}
}
