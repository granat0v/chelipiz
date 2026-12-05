package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.passive.TameableEntity;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class FollowOwnerGoal extends Goal {
	private TameableEntity tameable;
	private LivingEntity owner;
	private double speed;
	private EntityNavigation navigation;
	private int updateCountdownTicks;
	private float maxDistance;
	private float minDistance;
	private float oldWaterPathfindingPenalty;
	public FollowOwnerGoal(TameableEntity tameable, double speed, float minDistance, float maxDistance) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public FollowOwnerGoal() {}
}
