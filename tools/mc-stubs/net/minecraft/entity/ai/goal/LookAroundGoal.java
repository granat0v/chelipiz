package net.minecraft.entity.ai.goal;

import net.minecraft.entity.mob.MobEntity;
import java.util.EnumSet;

public class LookAroundGoal extends Goal {
	private static float START_CHANCE;
	private static int LOOK_TIME_BASE;
	private static int LOOK_TIME_JITTER;
	private MobEntity mob;
	private double deltaX;
	private double deltaZ;
	private int lookTime;
	public LookAroundGoal(MobEntity mob) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public LookAroundGoal() {}
}
