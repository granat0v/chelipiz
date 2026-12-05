package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.AboveGroundTargeting;
import net.minecraft.entity.ai.NoPenaltySolidTargeting;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class FlyGoal extends WanderAroundFarGoal {
	private static int FLY_HORIZONTAL_RANGE;
	private static int FLY_VERTICAL_RANGE;
	private static int SOLID_VERTICAL_RANGE;
	private static int SOLID_VERTICAL_OFFSET;
	private static float HALF_PI;
	public FlyGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
	protected Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
	public FlyGoal() {}
}
