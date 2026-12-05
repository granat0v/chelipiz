package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.brain.task.TargetUtil;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class WanderAroundPointOfInterestGoal extends WanderAroundGoal {
	private static int HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	private static int POI_SEARCH_RADIUS;
	private static float HALF_PI;
	public WanderAroundPointOfInterestGoal(PathAwareEntity entity, double speed, boolean canDespawn) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	protected Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
	public WanderAroundPointOfInterestGoal() {}
}
