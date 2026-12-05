package net.minecraft.entity.ai.goal;

import net.minecraft.entity.passive.AnimalEntity;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class FollowParentGoal extends Goal {
	public static int HORIZONTAL_CHECK_RANGE;
	public static int VERTICAL_CHECK_RANGE;
	public static int MIN_DISTANCE;
	private static double MIN_FOLLOW_DISTANCE_SQ;
	private static double MAX_FOLLOW_DISTANCE_SQ;
	private static int UPDATE_INTERVAL_TICKS;
	private AnimalEntity animal;
	private AnimalEntity parent;
	private double speed;
	private int delay;
	public FollowParentGoal(AnimalEntity animal, double speed) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public FollowParentGoal() {}
}
