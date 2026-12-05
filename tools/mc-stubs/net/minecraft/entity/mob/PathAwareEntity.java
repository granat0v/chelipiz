package net.minecraft.entity.mob;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.PrioritizedGoal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;

public abstract class PathAwareEntity extends MobEntity {
	private static float LEASH_FOLLOW_DISTANCE;
	public PathAwareEntity(EntityType<? extends PathAwareEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldAccess world, SpawnReason spawnReason) { throw new UnsupportedOperationException(); }
	public boolean isNavigating() { throw new UnsupportedOperationException(); }
	public boolean isPanicking() { throw new UnsupportedOperationException(); }
	protected boolean shouldFollowLeash() { throw new UnsupportedOperationException(); }
	public void onShortLeashTick(Entity entity) { throw new UnsupportedOperationException(); }
	public void beforeLeashTick(Entity leashHolder) { throw new UnsupportedOperationException(); }
	protected double getFollowLeashSpeed() { throw new UnsupportedOperationException(); }
	public PathAwareEntity() {}
}
