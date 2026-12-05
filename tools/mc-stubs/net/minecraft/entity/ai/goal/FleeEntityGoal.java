package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

public class FleeEntityGoal<T> extends Goal {
	private static double FLEE_SEARCH_HEIGHT;
	private static int FLEE_SEARCH_HORIZONTAL;
	private static int FLEE_SEARCH_VERTICAL;
	private static double FAST_SPEED_THRESHOLD_SQ;
	protected PathAwareEntity mob;
	private double slowSpeed;
	private double fastSpeed;
	protected T targetEntity;
	protected float fleeDistance;
	protected Path fleePath;
	protected EntityNavigation fleeingEntityNavigation;
	protected Class<T> classToFleeFrom;
	protected Predicate<? super LivingEntity> extraInclusionSelector;
	protected Predicate<? super LivingEntity> inclusionSelector;
	private TargetPredicate withinRangePredicate;
	public FleeEntityGoal(PathAwareEntity mob, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) { throw new UnsupportedOperationException(); }
	public FleeEntityGoal(PathAwareEntity mob, Class<T> fleeFromType, Predicate<LivingEntity> extraInclusionSelector, float distance, double slowSpeed, double fastSpeed, Predicate<? super LivingEntity> inclusionSelector) { throw new UnsupportedOperationException(); }
	public FleeEntityGoal(PathAwareEntity mob, Class<T> classToFleeFrom, float fleeDistance, double slowSpeed, double fastSpeed, Predicate<? super LivingEntity> inclusionSelector) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public FleeEntityGoal() {}
}
