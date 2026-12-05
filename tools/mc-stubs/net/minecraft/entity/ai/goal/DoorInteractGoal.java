package net.minecraft.entity.ai.goal;

import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.entity.ai.NavigationConditions;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;

public abstract class DoorInteractGoal extends Goal {
	private static double DOOR_REACH_DISTANCE_SQ;
	private static int PATH_LOOKAHEAD;
	protected MobEntity mob;
	protected BlockPos doorPos;
	protected boolean doorValid;
	private boolean shouldStop;
	private float offsetX;
	private float offsetZ;
	public DoorInteractGoal(MobEntity mob) { throw new UnsupportedOperationException(); }
	protected boolean isDoorOpen() { throw new UnsupportedOperationException(); }
	protected void setDoorOpen(boolean open) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public DoorInteractGoal() {}
}
