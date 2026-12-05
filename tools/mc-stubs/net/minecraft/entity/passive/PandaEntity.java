package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTables;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.function.IntFunction;

public class PandaEntity extends AnimalEntity {
	private static TrackedData<Integer> ASK_FOR_BAMBOO_TICKS;
	private static TrackedData<Integer> SNEEZE_PROGRESS;
	private static TrackedData<Integer> EATING_TICKS;
	private static TrackedData<Byte> MAIN_GENE;
	private static TrackedData<Byte> HIDDEN_GENE;
	private static TrackedData<Byte> PANDA_FLAGS;
	static TargetPredicate ASK_FOR_BAMBOO_TARGET;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	private static int SNEEZING_FLAG;
	private static int PLAYING_FLAG;
	private static int SITTING_FLAG;
	private static int LYING_ON_BACK_FLAG;
	private static int EATING_ANIMATION_INTERVAL;
	private static int EATING_PARTICLES_COUNT;
	private static int MAX_GENE_ID;
	private static int BAMBOO_SEARCH_RADIUS;
	private static int BAMBOO_SEARCH_HEIGHT;
	public static int MAIN_GENE_MUTATION_CHANCE;
	private static int HIDDEN_GENE_MUTATION_CHANCE;
	public boolean shouldGetRevenge;
	public boolean shouldAttack;
	public int playingTicks;
	private Vec3d playingJump;
	private float sittingAnimationProgress;
	private float lastSittingAnimationProgress;
	private float lieOnBackAnimationProgress;
	private float lastLieOnBackAnimationProgress;
	private float rollOverAnimationProgress;
	private float lastRollOverAnimationProgress;
	public PandaEntity.LookAtEntityGoal lookAtPlayerGoal;
	public PandaEntity(EntityType<? extends PandaEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected boolean canDispenserEquipSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public int getAskForBambooTicks() { throw new UnsupportedOperationException(); }
	public void setAskForBambooTicks(int askForBambooTicks) { throw new UnsupportedOperationException(); }
	public boolean isSneezing() { throw new UnsupportedOperationException(); }
	public boolean isSitting() { throw new UnsupportedOperationException(); }
	public void setSitting(boolean sitting) { throw new UnsupportedOperationException(); }
	public boolean isLyingOnBack() { throw new UnsupportedOperationException(); }
	public void setLyingOnBack(boolean lyingOnBack) { throw new UnsupportedOperationException(); }
	public boolean isEating() { throw new UnsupportedOperationException(); }
	public void setEating(boolean eating) { throw new UnsupportedOperationException(); }
	private int getEatingTicks() { throw new UnsupportedOperationException(); }
	private void setEatingTicks(int eatingTicks) { throw new UnsupportedOperationException(); }
	public void setSneezing(boolean sneezing) { throw new UnsupportedOperationException(); }
	public int getSneezeProgress() { throw new UnsupportedOperationException(); }
	public void setSneezeProgress(int sneezeProgress) { throw new UnsupportedOperationException(); }
	public PandaEntity.Gene getMainGene() { throw new UnsupportedOperationException(); }
	public void setMainGene(PandaEntity.Gene gene) { throw new UnsupportedOperationException(); }
	public PandaEntity.Gene getHiddenGene() { throw new UnsupportedOperationException(); }
	public void setHiddenGene(PandaEntity.Gene gene) { throw new UnsupportedOperationException(); }
	public boolean isPlaying() { throw new UnsupportedOperationException(); }
	public void setPlaying(boolean playing) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	private boolean hasPandaFlag(int bitmask) { throw new UnsupportedOperationException(); }
	private void setPandaFlag(int mask, boolean value) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createPandaAttributes() { throw new UnsupportedOperationException(); }
	public PandaEntity.Gene getProductGene() { throw new UnsupportedOperationException(); }
	public boolean isLazy() { throw new UnsupportedOperationException(); }
	public boolean isWorried() { throw new UnsupportedOperationException(); }
	public boolean isPlayful() { throw new UnsupportedOperationException(); }
	public boolean isBrown() { throw new UnsupportedOperationException(); }
	public boolean isWeak() { throw new UnsupportedOperationException(); }
	public boolean isAttacking() { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	public void playAttackSound() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isScaredByThunderstorm() { throw new UnsupportedOperationException(); }
	private void updateEatingAnimation() { throw new UnsupportedOperationException(); }
	private void playEatingAnimation() { throw new UnsupportedOperationException(); }
	private void updateSittingAnimation() { throw new UnsupportedOperationException(); }
	private void updateLieOnBackAnimation() { throw new UnsupportedOperationException(); }
	private void updateRollOverAnimation() { throw new UnsupportedOperationException(); }
	public float getSittingAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getLieOnBackAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getRollOverAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	private void updatePlaying() { throw new UnsupportedOperationException(); }
	private void sneeze() { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public void initGenes(PandaEntity mother, PandaEntity father) { throw new UnsupportedOperationException(); }
	private PandaEntity.Gene getRandomGene() { throw new UnsupportedOperationException(); }
	public void resetAttributes() { throw new UnsupportedOperationException(); }
	void stop() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean isIdle() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	private static boolean canEatFromGround(ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	static class AttackGoal extends MeleeAttackGoal {
		private PandaEntity panda;
		public AttackGoal(PandaEntity panda, double speed, boolean pauseWhenMobIdle) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public AttackGoal() {}
	}
	public enum Gene implements StringIdentifiable {
		NORMAL, LAZY, WORRIED, PLAYFUL, BROWN, WEAK, AGGRESSIVE;
		Gene() {}
		public static Codec<PandaEntity.Gene> CODEC;
		private static IntFunction<PandaEntity.Gene> BY_ID;
		private static int MAX_GENE_ID;
		private int id;
		private String name;
		private boolean recessive;
		Gene(int id, String name, boolean recessive) { throw new UnsupportedOperationException(); }
		public int getId() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public boolean isRecessive() { throw new UnsupportedOperationException(); }
		static PandaEntity.Gene getProductGene(PandaEntity.Gene mainGene, PandaEntity.Gene hiddenGene) { throw new UnsupportedOperationException(); }
		public static PandaEntity.Gene byId(int id) { throw new UnsupportedOperationException(); }
		public static PandaEntity.Gene createRandom(Random random) { throw new UnsupportedOperationException(); }
	}
	static class LieOnBackGoal extends Goal {
		private PandaEntity panda;
		private int nextLieOnBackAge;
		public LieOnBackGoal(PandaEntity panda) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public LieOnBackGoal() {}
	}
	static class LookAtEntityGoal extends net.minecraft.entity.ai.goal.LookAtEntityGoal {
		private PandaEntity panda;
		public LookAtEntityGoal(PandaEntity panda, Class<? extends LivingEntity> targetType, float range) { throw new UnsupportedOperationException(); }
		public void setTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public LookAtEntityGoal() {}
	}
	static class PandaEscapeDangerGoal extends EscapeDangerGoal {
		private PandaEntity panda;
		public PandaEscapeDangerGoal(PandaEntity panda, double speed) { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public PandaEscapeDangerGoal() {}
	}
	static class PandaFleeGoal<T> extends FleeEntityGoal<T> {
		private PandaEntity panda;
		public PandaFleeGoal(PandaEntity panda, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public PandaFleeGoal() {}
	}
	static class PandaMateGoal extends AnimalMateGoal {
		private PandaEntity panda;
		private int nextAskPlayerForBambooAge;
		public PandaMateGoal(PandaEntity panda, double chance) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		private boolean isBambooClose() { throw new UnsupportedOperationException(); }
		public PandaMateGoal() {}
	}
	static class PandaMoveControl extends MoveControl {
		private PandaEntity panda;
		public PandaMoveControl(PandaEntity panda) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public PandaMoveControl() {}
	}
	static class PandaRevengeGoal extends RevengeGoal {
		private PandaEntity panda;
		public PandaRevengeGoal(PandaEntity panda, Class<?>... noRevengeTypes) { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		protected void setMobEntityTarget(MobEntity mob, LivingEntity target) { throw new UnsupportedOperationException(); }
		public PandaRevengeGoal() {}
	}
	class PickUpFoodGoal extends Goal {
		private int startAge;
		public PickUpFoodGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
	}
	static class PlayGoal extends Goal {
		private PandaEntity panda;
		public PlayGoal(PandaEntity panda) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public boolean canStop() { throw new UnsupportedOperationException(); }
		public PlayGoal() {}
	}
	static class SneezeGoal extends Goal {
		private PandaEntity panda;
		public SneezeGoal(PandaEntity panda) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public SneezeGoal() {}
	}
	public PandaEntity() {}
}
