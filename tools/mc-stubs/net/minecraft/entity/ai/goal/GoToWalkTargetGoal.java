package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;
import java.util.EnumSet;

public class GoToWalkTargetGoal extends Goal {
	private static int SEARCH_HORIZONTAL_RANGE;
	private static int SEARCH_VERTICAL_RANGE;
	private PathAwareEntity mob;
	private double targetX;
	private double targetY;
	private double targetZ;
	private double speed;
	public GoToWalkTargetGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public GoToWalkTargetGoal() {}
}
