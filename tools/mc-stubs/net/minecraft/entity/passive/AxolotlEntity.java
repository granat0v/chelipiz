package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.control.AquaticMoveControl;
import net.minecraft.entity.ai.control.YawAdjustingLookControl;
import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.*;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.timeline.EasingType;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.IntFunction;

public class AxolotlEntity extends AnimalEntity implements Bucketable {
	public static int PLAY_DEAD_TICKS;
	private static int ANIMATION_INTERPOLATION_TICKS;
	protected static ImmutableList<? extends SensorType<? extends Sensor<? super AxolotlEntity>>> SENSORS;
	protected static ImmutableList<? extends MemoryModuleType<?>> MEMORY_MODULES;
	private static TrackedData<Integer> VARIANT;
	private static TrackedData<Boolean> PLAYING_DEAD;
	private static TrackedData<Boolean> FROM_BUCKET;
	public static double BUFF_RANGE;
	public static int BLUE_BABY_CHANCE;
	private static int MAX_AIR;
	public static String VARIANT_KEY;
	private static int HYDRATION_BY_POTION;
	private static int MAX_REGENERATION_BUFF_DURATION;
	private static boolean DEFAULT_FROM_BUCKET;
	public InterpolatedFlipFlop playingDeadFf;
	public InterpolatedFlipFlop inWaterFf;
	public InterpolatedFlipFlop onGroundFf;
	public InterpolatedFlipFlop isMovingFf;
	private static int BUFF_DURATION;
	public AxolotlEntity(EntityType<? extends AxolotlEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void playAmbientSound() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public void baseTick() { throw new UnsupportedOperationException(); }
	private void tickClient() { throw new UnsupportedOperationException(); }
	protected void tickAir(ServerWorld world, int air) { throw new UnsupportedOperationException(); }
	public void hydrateFromPotion() { throw new UnsupportedOperationException(); }
	public int getMaxAir() { throw new UnsupportedOperationException(); }
	public AxolotlEntity.Variant getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(AxolotlEntity.Variant variant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	private static boolean shouldBabyBeDifferent(Random random) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	public void setPlayingDead(boolean playingDead) { throw new UnsupportedOperationException(); }
	public boolean isPlayingDead() { throw new UnsupportedOperationException(); }
	public boolean isFromBucket() { throw new UnsupportedOperationException(); }
	public void setFromBucket(boolean fromBucket) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createAxolotlAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	public void playAttackSound() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public int getMaxLookPitchChange() { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void copyDataToStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void copyDataFromNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public ItemStack getBucketItem() { throw new UnsupportedOperationException(); }
	public SoundEvent getBucketFillSound() { throw new UnsupportedOperationException(); }
	public boolean canTakeDamage() { throw new UnsupportedOperationException(); }
	public static void appreciatePlayer(ServerWorld world, AxolotlEntity axolotl, LivingEntity target) { throw new UnsupportedOperationException(); }
	public void buffPlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean cannotDespawn() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSplashSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getSwimSound() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<AxolotlEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<AxolotlEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	protected void eat(PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends LivingEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static class AxolotlData extends PassiveEntity.PassiveData {
		public AxolotlEntity.Variant[] variants;
		public AxolotlData(AxolotlEntity.Variant... variants) { throw new UnsupportedOperationException(); }
		public AxolotlEntity.Variant getRandomVariant(Random random) { throw new UnsupportedOperationException(); }
		public AxolotlData() {}
	}
	class AxolotlLookControl extends YawAdjustingLookControl {
		public AxolotlLookControl(AxolotlEntity axolotl, int yawAdjustThreshold) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public AxolotlLookControl() {}
	}
	static class AxolotlMoveControl extends AquaticMoveControl {
		private AxolotlEntity axolotl;
		public AxolotlMoveControl(AxolotlEntity axolotl) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public AxolotlMoveControl() {}
	}
	public static enum State {
		PLAYING_DEAD, IN_WATER, ON_GROUND, IN_AIR;
	}
	public static enum Variant implements StringIdentifiable {
		LUCY, WILD, GOLD, CYAN, BLUE;
		Variant() {}
		public static AxolotlEntity.Variant DEFAULT;
		private static IntFunction<AxolotlEntity.Variant> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, AxolotlEntity.Variant> PACKET_CODEC;
		public static Codec<AxolotlEntity.Variant> CODEC;
		public static Codec<AxolotlEntity.Variant> INDEX_CODEC;
		private int index;
		private String id;
		private boolean natural;
		Variant(int index, String id, boolean natural) { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
		public String getId() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public static AxolotlEntity.Variant byIndex(int index) { throw new UnsupportedOperationException(); }
		public static AxolotlEntity.Variant getRandomNatural(Random random) { throw new UnsupportedOperationException(); }
		public static AxolotlEntity.Variant getRandomUnnatural(Random random) { throw new UnsupportedOperationException(); }
		private static AxolotlEntity.Variant getRandom(Random random, boolean natural) { throw new UnsupportedOperationException(); }
	}
	public AxolotlEntity() {}
}
