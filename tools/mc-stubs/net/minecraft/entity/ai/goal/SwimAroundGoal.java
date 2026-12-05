package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.brain.task.TargetUtil;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class SwimAroundGoal extends WanderAroundGoal {
	private static int SWIM_HORIZONTAL_RANGE;
	private static int SWIM_VERTICAL_RANGE;
	public SwimAroundGoal(PathAwareEntity mob, double speed, int chance) { throw new UnsupportedOperationException(); }
	protected Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
	public SwimAroundGoal() {}
}
