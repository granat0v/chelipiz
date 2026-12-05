package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class WanderAroundFarGoal extends WanderAroundGoal {
	public static float CHANCE;
	private static int WATER_HORIZONTAL_RANGE;
	private static int LAND_HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	protected float probability;
	public WanderAroundFarGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
	public WanderAroundFarGoal(PathAwareEntity mob, double speed, float probability) { throw new UnsupportedOperationException(); }
	protected Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
	public WanderAroundFarGoal() {}
}
