package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.server.world.ServerWorld;
import java.util.Optional;

public class BreedTask extends MultiTickTask<AnimalEntity> {
	private static int MAX_RANGE;
	private static int MIN_BREED_TIME;
	private static int MAX_BREED_DELAY_EXTRA;
	private static int RUN_TIME;
	private static int DEFAULT_APPROACH_DISTANCE;
	private EntityType<? extends AnimalEntity> targetType;
	private float speed;
	private int approachDistance;
	private long breedTime;
	public BreedTask(EntityType<? extends AnimalEntity> targetType) { throw new UnsupportedOperationException(); }
	public BreedTask(EntityType<? extends AnimalEntity> targetType, float speed, int approachDistance) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, AnimalEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	private AnimalEntity getBreedTarget(AnimalEntity animal) { throw new UnsupportedOperationException(); }
	private boolean hasBreedTarget(AnimalEntity animal) { throw new UnsupportedOperationException(); }
	private Optional<? extends AnimalEntity> findBreedTarget(AnimalEntity animal) { throw new UnsupportedOperationException(); }
	public BreedTask() {}
}
