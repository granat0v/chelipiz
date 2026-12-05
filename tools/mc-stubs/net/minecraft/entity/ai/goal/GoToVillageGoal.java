package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class GoToVillageGoal extends Goal {
	private static int ARRIVAL_DISTANCE;
	private static int SEARCH_HORIZONTAL_RANGE;
	private static int SEARCH_VERTICAL_RANGE;
	private static int POI_NEAR_RADIUS;
	private static double WAYPOINT_BLEND;
	private static double WAYPOINT_STEP;
	private static int RANDOM_WAYPOINT_RANGE;
	private PathAwareEntity mob;
	private int searchRange;
	private BlockPos targetPosition;
	public GoToVillageGoal(PathAwareEntity mob, int searchRange) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void findOtherWaypoint() { throw new UnsupportedOperationException(); }
	public GoToVillageGoal() {}
}
