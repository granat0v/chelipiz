package net.minecraft.entity.raid;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.MoveToRaidCenterGoal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.IllagerEntity;
import net.minecraft.entity.mob.PatrolEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.raid.Raid;
import net.minecraft.village.raid.RaidManager;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestTypes;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

public abstract class RaiderEntity extends PatrolEntity {
	protected static TrackedData<Boolean> CELEBRATING;
	static Predicate<ItemEntity> OBTAINABLE_OMINOUS_BANNER_PREDICATE;
	private static int DEFAULT_WAVE;
	private static boolean DEFAULT_ABLE_TO_JOIN_RAID;
	protected Raid raid;
	private int wave;
	private boolean ableToJoinRaid;
	private int outOfRaidCounter;
	public RaiderEntity(EntityType<? extends RaiderEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public abstract void addBonusForWave(ServerWorld world, int wave, boolean unused);
	public boolean canJoinRaid() { throw new UnsupportedOperationException(); }
	public void setAbleToJoinRaid(boolean ableToJoinRaid) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void updateDespawnCounter() { throw new UnsupportedOperationException(); }
	public void onDeath(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean hasNoRaid() { throw new UnsupportedOperationException(); }
	public void setRaid(Raid raid) { throw new UnsupportedOperationException(); }
	public Raid getRaid() { throw new UnsupportedOperationException(); }
	public boolean isCaptain() { throw new UnsupportedOperationException(); }
	public boolean hasRaid() { throw new UnsupportedOperationException(); }
	public boolean hasActiveRaid() { throw new UnsupportedOperationException(); }
	public void setWave(int wave) { throw new UnsupportedOperationException(); }
	public int getWave() { throw new UnsupportedOperationException(); }
	public boolean isCelebrating() { throw new UnsupportedOperationException(); }
	public void setCelebrating(boolean celebrating) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void loot(ServerWorld world, ItemEntity itemEntity) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public boolean cannotDespawn() { throw new UnsupportedOperationException(); }
	public int getOutOfRaidCounter() { throw new UnsupportedOperationException(); }
	public void setOutOfRaidCounter(int outOfRaidCounter) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public abstract SoundEvent getCelebratingSound();
	static class AttackHomeGoal extends Goal {
		private RaiderEntity raider;
		private double speed;
		private BlockPos home;
		private List<BlockPos> lastHomes;
		private int distance;
		private boolean finished;
		public AttackHomeGoal(RaiderEntity raider, double speed, int distance) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		private boolean isRaiding() { throw new UnsupportedOperationException(); }
		private boolean tryFindHome() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private boolean canLootHome(BlockPos pos) { throw new UnsupportedOperationException(); }
		private void purgeMemory() { throw new UnsupportedOperationException(); }
		public AttackHomeGoal() {}
	}
	public class CelebrateGoal extends Goal {
		private RaiderEntity raider;
		public CelebrateGoal(RaiderEntity raider) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public CelebrateGoal() {}
	}
	protected static class PatrolApproachGoal extends Goal {
		private RaiderEntity raider;
		private float squaredDistance;
		public TargetPredicate closeRaiderPredicate;
		public PatrolApproachGoal(IllagerEntity raider, float distance) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public PatrolApproachGoal() {}
	}
	public class PickUpBannerAsLeaderGoal<T> extends Goal {
		private T actor;
		private Int2LongOpenHashMap bannerItemCache;
		private Path path;
		private ItemEntity bannerItemEntity;
		public PickUpBannerAsLeaderGoal(T actor) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		private boolean shouldStop() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public PickUpBannerAsLeaderGoal() {}
	}
	public RaiderEntity() {}
}
