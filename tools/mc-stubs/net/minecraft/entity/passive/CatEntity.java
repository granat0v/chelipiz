package net.minecraft.entity.passive;

import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.spawn.SpawnContext;
import net.minecraft.item.DyeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTables;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class CatEntity extends TameableEntity {
	public static double CROUCHING_SPEED;
	public static double NORMAL_SPEED;
	public static double SPRINTING_SPEED;
	private static int TAME_CHANCE_DENOMINATOR;
	private static int BEG_SOUND_INTERVAL;
	private static int PURR_INTERVAL;
	private static int RARE_AMBIENT_CHANCE;
	private static int DESPAWN_AGE_THRESHOLD;
	private static TrackedData<RegistryEntry<CatVariant>> CAT_VARIANT;
	private static TrackedData<Boolean> IN_SLEEPING_POSE;
	private static TrackedData<Boolean> HEAD_DOWN;
	private static TrackedData<Integer> COLLAR_COLOR;
	private static RegistryKey<CatVariant> DEFAULT_VARIANT;
	private static DyeColor DEFAULT_COLLAR_COLOR;
	private CatFleeGoal<PlayerEntity> fleeGoal;
	private TemptGoal temptGoal;
	private float sleepAnimation;
	private float lastSleepAnimation;
	private float tailCurlAnimation;
	private float lastTailCurlAnimation;
	private boolean nearSleepingPlayer;
	private float headDownAnimation;
	private float lastHeadDownAnimation;
	public CatEntity(EntityType<? extends CatEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public RegistryEntry<CatVariant> getVariant() { throw new UnsupportedOperationException(); }
	private void setVariant(RegistryEntry<CatVariant> variant) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public void setInSleepingPose(boolean sleeping) { throw new UnsupportedOperationException(); }
	public boolean isInSleepingPose() { throw new UnsupportedOperationException(); }
	void setHeadDown(boolean headDown) { throw new UnsupportedOperationException(); }
	boolean isHeadDown() { throw new UnsupportedOperationException(); }
	public DyeColor getCollarColor() { throw new UnsupportedOperationException(); }
	private void setCollarColor(DyeColor color) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	public void hiss() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createCatAttributes() { throw new UnsupportedOperationException(); }
	protected void playEatSound() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void updateAnimations() { throw new UnsupportedOperationException(); }
	public boolean isNearSleepingPlayer() { throw new UnsupportedOperationException(); }
	private void updateSleepAnimation() { throw new UnsupportedOperationException(); }
	private void updateHeadDownAnimation() { throw new UnsupportedOperationException(); }
	public float getSleepAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getTailCurlAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getHeadDownAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public CatEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public void setTamed(boolean tamed, boolean updateAttributes) { throw new UnsupportedOperationException(); }
	protected void onTamedChanged() { throw new UnsupportedOperationException(); }
	private void tryTame(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean bypassesSteppingEffects() { throw new UnsupportedOperationException(); }
	static class CatFleeGoal<T> extends FleeEntityGoal<T> {
		private CatEntity cat;
		public CatFleeGoal(CatEntity cat, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public CatFleeGoal() {}
	}
	static class SleepWithOwnerGoal extends Goal {
		private CatEntity cat;
		private PlayerEntity owner;
		private BlockPos bedPos;
		private int ticksOnBed;
		public SleepWithOwnerGoal(CatEntity cat) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		private boolean isBedOccupied() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		private void dropMorningGifts() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public SleepWithOwnerGoal() {}
	}
	static class TemptGoal extends net.minecraft.entity.ai.goal.TemptGoal {
		private PlayerEntity player;
		private CatEntity cat;
		public TemptGoal(CatEntity cat, double speed, Predicate<ItemStack> foodPredicate, boolean canBeScared) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected boolean canBeScared() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public TemptGoal() {}
	}
	public CatEntity() {}
}
