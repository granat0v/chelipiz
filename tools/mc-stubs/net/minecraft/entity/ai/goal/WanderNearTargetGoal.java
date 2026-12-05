package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class WanderNearTargetGoal extends Goal {
	private static int WANDER_HORIZONTAL_RANGE;
	private static int WANDER_VERTICAL_RANGE;
	private static float HALF_PI;
	private PathAwareEntity mob;
	private double speed;
	private float maxDistance;
	private LivingEntity target;
	private double targetX;
	private double targetY;
	private double targetZ;
	public WanderNearTargetGoal(PathAwareEntity mob, double speed, float maxDistance) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public WanderNearTargetGoal() {}
}
