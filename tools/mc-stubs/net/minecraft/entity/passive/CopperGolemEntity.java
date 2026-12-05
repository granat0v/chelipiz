package net.minecraft.entity.passive;

import com.mojang.serialization.Dynamic;
import net.minecraft.block.*;
import net.minecraft.block.entity.CopperGolemStatueBlockEntity;
import net.minecraft.block.entity.ViewerCountManager;
import net.minecraft.block.enums.ChestType;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.task.TargetUtil;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public class CopperGolemEntity extends GolemEntity implements ContainerUser, Shearable {
	private static long OXIDATION_AGE_UNSET;
	private static long OXIDATION_AGE_PAUSED;
	private static int MIN_OXIDATION_AGE_TICKS;
	private static int MAX_OXIDATION_AGE_TICKS;
	private static int TRANSPORT_COOLDOWN_MIN;
	private static int TRANSPORT_COOLDOWN_MAX;
	private static float NAVIGATION_FOLLOW_RANGE;
	private static float OXIDATION_CHANCE_PER_TICK;
	private static int SPIN_HEAD_COOLDOWN_MIN;
	private static int SPIN_HEAD_COOLDOWN_MAX;
	private static TrackedData<Oxidizable.OxidationLevel> OXIDATION_LEVEL;
	private static TrackedData<CopperGolemState> COPPER_GOLEM_STATE;
	private BlockPos targetContainer;
	private UUID lastStruckLightning;
	private long nextOxidationAge;
	private int spinHeadTimer;
	private AnimationState spinHeadAnimationState;
	private AnimationState gettingItemAnimationState;
	private AnimationState gettingNoItemAnimationState;
	private AnimationState droppingItemAnimationState;
	private AnimationState droppingNoItemAnimationState;
	public static EquipmentSlot POPPY_SLOT;
	public CopperGolemEntity(EntityType<? extends GolemEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createCopperGolemAttributes() { throw new UnsupportedOperationException(); }
	public CopperGolemState getState() { throw new UnsupportedOperationException(); }
	public void setState(CopperGolemState state) { throw new UnsupportedOperationException(); }
	public Oxidizable.OxidationLevel getOxidationLevel() { throw new UnsupportedOperationException(); }
	public void setOxidationLevel(Oxidizable.OxidationLevel oxidationLevel) { throw new UnsupportedOperationException(); }
	public void setTargetContainerPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void resetTargetContainerPos() { throw new UnsupportedOperationException(); }
	public AnimationState getSpinHeadAnimationState() { throw new UnsupportedOperationException(); }
	public AnimationState getGettingItemAnimationState() { throw new UnsupportedOperationException(); }
	public AnimationState getGettingNoItemAnimationState() { throw new UnsupportedOperationException(); }
	public AnimationState getDroppingItemAnimationState() { throw new UnsupportedOperationException(); }
	public AnimationState getDroppingNoItemAnimationState() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<CopperGolemEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<CopperGolemEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void serverTick(ServerWorld world, Random random, long timeOfDay) { throw new UnsupportedOperationException(); }
	private boolean canTurnIntoStatue(World world) { throw new UnsupportedOperationException(); }
	private void turnIntoStatue(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void clientTick() { throw new UnsupportedOperationException(); }
	public void onSpawn(Oxidizable.OxidationLevel oxidationLevel) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public void playSpawnSound() { throw new UnsupportedOperationException(); }
	private void playSpinHeadSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private SoundEvent getSpinHeadSound() { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public boolean isViewingContainerAt(ViewerCountManager viewerCountManager, BlockPos pos) { throw new UnsupportedOperationException(); }
	public double getContainerInteractionRange() { throw new UnsupportedOperationException(); }
	public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) { throw new UnsupportedOperationException(); }
	public boolean isShearable() { throw new UnsupportedOperationException(); }
	protected void dropInventory(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void applyDamage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	public CopperGolemEntity() {}
}
