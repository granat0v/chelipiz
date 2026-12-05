package net.minecraft.entity.ai.goal;

import net.minecraft.entity.MovementType;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class ChaseBoatGoal extends Goal {
	private static float APPROACH_SPEED;
	private static float FOLLOW_SPEED;
	private static float NEAR_BOAT_DISTANCE;
	private static float FAR_BOAT_DISTANCE;
	private static double BOAT_SEARCH_RADIUS;
	private static int UPDATE_INTERVAL_TICKS;
	private static int AHEAD_OFFSET;
	private int updateCountdownTicks;
	private PathAwareEntity mob;
	private PlayerEntity passenger;
	private ChaseBoatState state;
	public ChaseBoatGoal(PathAwareEntity mob) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean canStop() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ChaseBoatGoal() {}
}
