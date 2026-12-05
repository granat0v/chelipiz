package net.minecraft.entity.ai.goal;

import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class PrioritizedGoal extends Goal {
	private Goal goal;
	private int priority;
	private boolean running;
	public PrioritizedGoal(int priority, Goal goal) { throw new UnsupportedOperationException(); }
	public boolean canBeReplacedBy(PrioritizedGoal other) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public boolean canStop() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	protected int getTickCount(int ticks) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void setControls(EnumSet<Goal.Control> controls) { throw new UnsupportedOperationException(); }
	public EnumSet<Goal.Control> getControls() { throw new UnsupportedOperationException(); }
	public boolean isRunning() { throw new UnsupportedOperationException(); }
	public int getPriority() { throw new UnsupportedOperationException(); }
	public Goal getGoal() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public PrioritizedGoal() {}
}
