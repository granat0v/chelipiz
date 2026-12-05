package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.TargetUtil;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.GameEventTags;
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
import net.minecraft.util.math.*;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import net.minecraft.world.event.EntityPositionSource;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.PositionSource;
import net.minecraft.world.event.Vibrations;
import net.minecraft.world.event.listener.EntityGameEventHandler;
import net.minecraft.world.event.listener.GameEventListener;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;

public class AllayEntity extends PathAwareEntity implements InventoryOwner, Vibrations {
	private static Vec3i ITEM_PICKUP_RANGE_EXPANDER;
	private static int MAX_ITEM_HOLD_ANIMATION_TICKS;
	private static float DANCE_CYCLE_TICKS;
	private static float SPIN_ANIMATION_TICKS;
	private static int DEFAULT_DUPLICATION_COOLDOWN;
	private static int DUPLICATION_COOLDOWN;
	private static int HEART_PARTICLE_COUNT;
	public static int NOTE_BLOCK_RANGE;
	private static TrackedData<Boolean> DANCING;
	private static TrackedData<Boolean> CAN_DUPLICATE;
	protected static ImmutableList<SensorType<? extends Sensor<? super AllayEntity>>> SENSORS;
	protected static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	public static ImmutableList<Float> THROW_SOUND_PITCHES;
	private EntityGameEventHandler<Vibrations.VibrationListener> gameEventHandler;
	private Vibrations.ListenerData vibrationListenerData;
	private Vibrations.Callback vibrationCallback;
	private EntityGameEventHandler<AllayEntity.JukeboxEventListener> jukeboxEventHandler;
	private SimpleInventory inventory;
	private BlockPos jukeboxPos;
	private long duplicationCooldown;
	private float itemHoldAnimationTicks;
	private float lastItemHoldAnimationTicks;
	private float danceTicks;
	private float spinningAnimationTicks;
	private float lastSpinningAnimationTicks;
	public AllayEntity(EntityType<? extends AllayEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected Brain.Profile<AllayEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<AllayEntity> getBrain() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createAllayAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void travel(Vec3d movementInput) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean isInSameTeam(Entity other) { throw new UnsupportedOperationException(); }
	private boolean isLikedBy(Entity player) { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected float getSoundVolume() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean canPickUpLoot() { throw new UnsupportedOperationException(); }
	public boolean isHoldingItem() { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private boolean isItemPickupCoolingDown() { throw new UnsupportedOperationException(); }
	protected ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void updateJukeboxPos(BlockPos jukeboxPos, boolean playing) { throw new UnsupportedOperationException(); }
	public SimpleInventory getInventory() { throw new UnsupportedOperationException(); }
	protected Vec3i getItemPickUpRangeExpander() { throw new UnsupportedOperationException(); }
	public boolean canGather(ServerWorld world, ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean areItemsEqual(ItemStack stack, ItemStack stack2) { throw new UnsupportedOperationException(); }
	private boolean areDifferentPotions(ItemStack stack, ItemStack stack2) { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public boolean isFlappingWings() { throw new UnsupportedOperationException(); }
	public void updateEventHandler(BiConsumer<EntityGameEventHandler<?>, ServerWorld> callback) { throw new UnsupportedOperationException(); }
	public boolean isDancing() { throw new UnsupportedOperationException(); }
	public void setDancing(boolean dancing) { throw new UnsupportedOperationException(); }
	private boolean shouldStopDancing() { throw new UnsupportedOperationException(); }
	public float getItemHoldAnimationTicks(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean isSpinning() { throw new UnsupportedOperationException(); }
	public float getSpinningAnimationTicks(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean areItemsDifferent(ItemStack stack, ItemStack stack2) { throw new UnsupportedOperationException(); }
	protected void dropInventory(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected boolean shouldFollowLeash() { throw new UnsupportedOperationException(); }
	private void tickDuplicationCooldown() { throw new UnsupportedOperationException(); }
	private void setDuplicationCooldown(long duplicationCooldown) { throw new UnsupportedOperationException(); }
	private void duplicate() { throw new UnsupportedOperationException(); }
	private void startDuplicationCooldown() { throw new UnsupportedOperationException(); }
	private boolean canDuplicate() { throw new UnsupportedOperationException(); }
	private void decrementStackUnlessInCreative(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	private void addHeartParticle() { throw new UnsupportedOperationException(); }
	public Vibrations.ListenerData getVibrationListenerData() { throw new UnsupportedOperationException(); }
	public Vibrations.Callback getVibrationCallback() { throw new UnsupportedOperationException(); }
	class JukeboxEventListener implements GameEventListener {
		private PositionSource positionSource;
		private int range;
		public JukeboxEventListener(PositionSource positionSource, int range) { throw new UnsupportedOperationException(); }
		public PositionSource getPositionSource() { throw new UnsupportedOperationException(); }
		public int getRange() { throw new UnsupportedOperationException(); }
		public boolean listen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) { throw new UnsupportedOperationException(); }
		public JukeboxEventListener() {}
	}
	class VibrationCallback implements Vibrations.Callback {
		private static int RANGE;
		private PositionSource positionSource;
		public int getRange() { throw new UnsupportedOperationException(); }
		public PositionSource getPositionSource() { throw new UnsupportedOperationException(); }
		public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
		public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, Entity sourceEntity, Entity entity, float distance) { throw new UnsupportedOperationException(); }
		public TagKey<GameEvent> getTag() { throw new UnsupportedOperationException(); }
	}
	public AllayEntity() {}
}
