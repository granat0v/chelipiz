package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraft.world.poi.PointOfInterestTypes;
import java.util.Optional;

public class VillagerBreedTask extends MultiTickTask<VillagerEntity> {
	private static float BREED_WALK_SPEED;
	private static int BREED_COMPLETION_RANGE;
	private static int BREED_DURATION_MIN;
	private static int BREED_DURATION_VARIANCE;
	private static int PARENT_COOLDOWN_TICKS;
	private static int CHILD_COOLDOWN_TICKS;
	private static byte STATUS_HEARTS;
	private static byte STATUS_SMOKE;
	private static byte STATUS_NO_HOME;
	private static double MAX_BREED_DIST_SQ;
	private static int HEART_PARTICLE_CHANCE;
	private static int HOME_SEARCH_RADIUS;
	private long breedEndTime;
	public VillagerBreedTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void goHome(ServerWorld world, VillagerEntity first, VillagerEntity second) { throw new UnsupportedOperationException(); }
	private boolean isReadyToBreed(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> getReachableHome(ServerWorld world, VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private boolean canReachHome(VillagerEntity villager, BlockPos pos, RegistryEntry<PointOfInterestType> poiType) { throw new UnsupportedOperationException(); }
	private Optional<VillagerEntity> createChild(ServerWorld world, VillagerEntity parent, VillagerEntity partner) { throw new UnsupportedOperationException(); }
	private void setChildHome(ServerWorld world, VillagerEntity child, BlockPos pos) { throw new UnsupportedOperationException(); }
}
