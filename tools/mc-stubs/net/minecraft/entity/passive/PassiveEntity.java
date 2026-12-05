package net.minecraft.entity.passive;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public abstract class PassiveEntity extends PathAwareEntity {
	private static TrackedData<Boolean> CHILD;
	public static int BABY_AGE;
	private static int HAPPY_TICKS;
	protected static int DEFAULT_AGE;
	protected static int DEFAULT_FORCED_AGE;
	protected int breedingAge;
	public int forcedAge;
	public int happyTicksRemaining;
	public PassiveEntity(EntityType<? extends PassiveEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public abstract PassiveEntity createChild(ServerWorld world, PassiveEntity entity);
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean isReadyToBreed() { throw new UnsupportedOperationException(); }
	public int getBreedingAge() { throw new UnsupportedOperationException(); }
	public void growUp(int age, boolean overGrow) { throw new UnsupportedOperationException(); }
	public void growUp(int age) { throw new UnsupportedOperationException(); }
	public void setBreedingAge(int age) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected void onGrowUp() { throw new UnsupportedOperationException(); }
	public boolean isBaby() { throw new UnsupportedOperationException(); }
	public void setBaby(boolean baby) { throw new UnsupportedOperationException(); }
	public static int toGrowUpAge(int breedingAge) { throw new UnsupportedOperationException(); }
	public int getForcedAge() { throw new UnsupportedOperationException(); }
	public int getHappyTicksRemaining() { throw new UnsupportedOperationException(); }
	public static class PassiveData implements EntityData {
		private static float DEFAULT_BABY_CHANCE;
		private int spawnCount;
		private boolean babyAllowed;
		private float babyChance;
		public PassiveData(boolean babyAllowed, float babyChance) { throw new UnsupportedOperationException(); }
		public PassiveData(boolean babyAllowed) { throw new UnsupportedOperationException(); }
		public PassiveData(float babyChance) { throw new UnsupportedOperationException(); }
		public int getSpawnedCount() { throw new UnsupportedOperationException(); }
		public void countSpawned() { throw new UnsupportedOperationException(); }
		public boolean canSpawnBaby() { throw new UnsupportedOperationException(); }
		public float getBabyChance() { throw new UnsupportedOperationException(); }
		public PassiveData() {}
	}
	public PassiveEntity() {}
}
