package net.minecraft.entity.passive;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.control.AquaticMoveControl;
import net.minecraft.entity.ai.control.YawAdjustingLookControl;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.SwimNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class TadpoleEntity extends FishEntity {
	private static int DEFAULT_TADPOLE_AGE;
	public static int MAX_TADPOLE_AGE;
	public static float WIDTH;
	public static float HEIGHT;
	private int tadpoleAge;
	protected static ImmutableList<SensorType<? extends Sensor<? super TadpoleEntity>>> SENSORS;
	protected static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	public TadpoleEntity(EntityType<? extends FishEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<TadpoleEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<TadpoleEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected SoundEvent getFlopSound() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createTadpoleAttributes() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean isFromBucket() { throw new UnsupportedOperationException(); }
	public void setFromBucket(boolean fromBucket) { throw new UnsupportedOperationException(); }
	public void copyDataToStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void copyDataFromNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public ItemStack getBucketItem() { throw new UnsupportedOperationException(); }
	public SoundEvent getBucketFillSound() { throw new UnsupportedOperationException(); }
	private boolean isFrogFood(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void eatSlimeBall(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	private void decrementItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	private int getTadpoleAge() { throw new UnsupportedOperationException(); }
	private void increaseAge(int seconds) { throw new UnsupportedOperationException(); }
	private void setTadpoleAge(int tadpoleAge) { throw new UnsupportedOperationException(); }
	private void growUp() { throw new UnsupportedOperationException(); }
	private int getTicksUntilGrowth() { throw new UnsupportedOperationException(); }
	public boolean shouldDropExperience() { throw new UnsupportedOperationException(); }
	public TadpoleEntity() {}
}
