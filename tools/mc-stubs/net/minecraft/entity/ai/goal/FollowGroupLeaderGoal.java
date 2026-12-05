package net.minecraft.entity.ai.goal;

import com.mojang.datafixers.DataFixUtils;
import net.minecraft.entity.passive.SchoolingFishEntity;
import java.util.List;
import java.util.function.Predicate;

public class FollowGroupLeaderGoal extends Goal {
	private static int MIN_SEARCH_DELAY;
	private static double GROUP_SEARCH_RADIUS;
	private static int MOVE_UPDATE_TICKS;
	private SchoolingFishEntity fish;
	private int moveDelay;
	private int checkSurroundingDelay;
	public FollowGroupLeaderGoal(SchoolingFishEntity fish) { throw new UnsupportedOperationException(); }
	protected int getSurroundingSearchDelay(SchoolingFishEntity entity) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public FollowGroupLeaderGoal() {}
}
