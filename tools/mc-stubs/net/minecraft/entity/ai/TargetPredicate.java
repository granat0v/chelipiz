package net.minecraft.entity.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.Difficulty;
import org.jspecify.annotations.Nullable;

public class TargetPredicate {
	public static TargetPredicate DEFAULT;
	private static double MIN_DISTANCE;
	private boolean attackable;
	private double baseMaxDistance;
	private boolean respectsVisibility;
	private boolean useDistanceScalingFactor;
	private TargetPredicate.EntityPredicate predicate;
	public TargetPredicate(boolean attackable) { throw new UnsupportedOperationException(); }
	public static TargetPredicate createAttackable() { throw new UnsupportedOperationException(); }
	public static TargetPredicate createNonAttackable() { throw new UnsupportedOperationException(); }
	public TargetPredicate copy() { throw new UnsupportedOperationException(); }
	public TargetPredicate setBaseMaxDistance(double baseMaxDistance) { throw new UnsupportedOperationException(); }
	public TargetPredicate ignoreVisibility() { throw new UnsupportedOperationException(); }
	public TargetPredicate ignoreDistanceScalingFactor() { throw new UnsupportedOperationException(); }
	public TargetPredicate setPredicate(TargetPredicate.EntityPredicate predicate) { throw new UnsupportedOperationException(); }
	public boolean test(ServerWorld world, LivingEntity tester, LivingEntity target) { throw new UnsupportedOperationException(); }
	public interface EntityPredicate {
		boolean test(LivingEntity target, ServerWorld world);
	}
	public TargetPredicate() {}
}
