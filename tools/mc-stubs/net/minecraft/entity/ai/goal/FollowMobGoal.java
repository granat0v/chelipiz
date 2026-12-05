package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.mob.MobEntity;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

public class FollowMobGoal extends Goal {
	private static int UPDATE_INTERVAL_TICKS;
	private MobEntity mob;
	private Predicate<MobEntity> targetPredicate;
	private MobEntity target;
	private double speed;
	private EntityNavigation navigation;
	private int updateCountdownTicks;
	private float minDistance;
	private float oldWaterPathFindingPenalty;
	private float maxDistance;
	public FollowMobGoal(MobEntity mob, double speed, float minDistance, float maxDistance) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public FollowMobGoal() {}
}
