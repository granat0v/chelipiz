package net.minecraft.entity.ai.goal;

import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import java.util.EnumSet;

public class GoToBedAndSleepGoal extends MoveToTargetPosGoal {
	private static int SEARCH_INTERVAL_TICKS;
	private CatEntity cat;
	public GoToBedAndSleepGoal(CatEntity cat, double speed, int range) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	protected int getInterval(PathAwareEntity mob) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public GoToBedAndSleepGoal() {}
}
