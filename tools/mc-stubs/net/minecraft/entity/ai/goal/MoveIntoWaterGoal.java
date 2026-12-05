package net.minecraft.entity.ai.goal;

import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class MoveIntoWaterGoal extends Goal {
	private static int WATER_SEARCH_RADIUS;
	private static double MOVE_SPEED;
	private PathAwareEntity mob;
	public MoveIntoWaterGoal(PathAwareEntity mob) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public MoveIntoWaterGoal() {}
}
