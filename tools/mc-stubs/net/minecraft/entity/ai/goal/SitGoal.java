package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.TameableEntity;
import java.util.EnumSet;

public class SitGoal extends Goal {
	private static double OWNER_NEAR_DISTANCE_SQ;
	private TameableEntity tameable;
	public SitGoal(TameableEntity tameable) { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public SitGoal() {}
}
