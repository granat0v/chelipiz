package net.minecraft.entity.mob;

import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.village.raid.Raid;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;

public abstract class PatrolEntity extends HostileEntity {
	private static float PATROL_LEADER_SPAWN_CHANCE;
	private static int MAX_BLOCK_LIGHT_FOR_SPAWN;
	private static double DESPAWN_DISTANCE_SQUARED;
	private static int PATROL_RANDOM_RANGE;
	private BlockPos patrolTarget;
	private boolean patrolLeader;
	private boolean patrolling;
	public PatrolEntity(EntityType<? extends PatrolEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean canLead() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends PatrolEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public void setPatrolTarget(BlockPos targetPos) { throw new UnsupportedOperationException(); }
	public BlockPos getPatrolTarget() { throw new UnsupportedOperationException(); }
	public boolean hasPatrolTarget() { throw new UnsupportedOperationException(); }
	public void setPatrolLeader(boolean patrolLeader) { throw new UnsupportedOperationException(); }
	public boolean isPatrolLeader() { throw new UnsupportedOperationException(); }
	public boolean hasNoRaid() { throw new UnsupportedOperationException(); }
	public void setRandomPatrolTarget() { throw new UnsupportedOperationException(); }
	protected boolean isRaidCenterSet() { throw new UnsupportedOperationException(); }
	protected void setPatrolling(boolean patrolling) { throw new UnsupportedOperationException(); }
	public static class PatrolGoal<T> extends Goal {
		private static int PATROL_SEARCH_COOLDOWN;
		private static double PATROL_NEAR_DISTANCE;
		private static double PATROL_SIDE_OFFSET;
		private static double PATROL_AHEAD_DISTANCE;
		private static int WANDER_RANGE;
		private T entity;
		private double leaderSpeed;
		private double followSpeed;
		private long nextPatrolSearchTime;
		public PatrolGoal(T entity, double leaderSpeed, double followSpeed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private List<PatrolEntity> findPatrolTargets() { throw new UnsupportedOperationException(); }
		private boolean wander() { throw new UnsupportedOperationException(); }
		public PatrolGoal() {}
	}
	public PatrolEntity() {}
}
