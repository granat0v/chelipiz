package net.minecraft.entity.ai.goal;

import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import java.util.EnumSet;

public abstract class MoveToTargetPosGoal extends Goal {
	private static int MIN_WAITING_TIME;
	private static int MIN_INTERVAL;
	protected PathAwareEntity mob;
	public double speed;
	protected int cooldown;
	protected int tryingTime;
	private int safeWaitingTime;
	protected BlockPos targetPos;
	private boolean reached;
	private int range;
	private int maxYDifference;
	protected int lowestY;
	public MoveToTargetPosGoal(PathAwareEntity mob, double speed, int range) { throw new UnsupportedOperationException(); }
	public MoveToTargetPosGoal(PathAwareEntity mob, double speed, int range, int maxYDifference) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	protected int getInterval(PathAwareEntity mob) { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	protected void startMovingToTarget() { throw new UnsupportedOperationException(); }
	public double getDesiredDistanceToTarget() { throw new UnsupportedOperationException(); }
	protected BlockPos getTargetPos() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean shouldResetPath() { throw new UnsupportedOperationException(); }
	protected boolean hasReached() { throw new UnsupportedOperationException(); }
	protected boolean findTargetPos() { throw new UnsupportedOperationException(); }
	protected abstract boolean isTargetPos(WorldView world, BlockPos pos);
	public MoveToTargetPosGoal() {}
}
