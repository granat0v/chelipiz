package net.minecraft.entity.ai.goal;

import net.minecraft.entity.mob.MobEntity;

public class LongDoorInteractGoal extends DoorInteractGoal {
	private static int OPEN_DURATION_TICKS;
	private boolean delayedClose;
	private int ticksLeft;
	public LongDoorInteractGoal(MobEntity mob, boolean delayedClose) { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public LongDoorInteractGoal() {}
}
