package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class ActiveTargetGoal<T> extends TrackTargetGoal {
	private static int DEFAULT_RECIPROCAL_CHANCE;
	protected Class<T> targetClass;
	protected int reciprocalChance;
	protected LivingEntity targetEntity;
	protected TargetPredicate targetPredicate;
	public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, boolean checkVisibility) { throw new UnsupportedOperationException(); }
	public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, boolean checkVisibility, TargetPredicate.EntityPredicate predicate) { throw new UnsupportedOperationException(); }
	public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, boolean checkVisibility, boolean checkCanNavigate) { throw new UnsupportedOperationException(); }
	public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, int reciprocalChance, boolean checkVisibility, boolean checkCanNavigate, TargetPredicate.EntityPredicate targetPredicate) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	protected Box getSearchBox(double distance) { throw new UnsupportedOperationException(); }
	protected void findClosestTarget() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void setTargetEntity(LivingEntity targetEntity) { throw new UnsupportedOperationException(); }
	private TargetPredicate getAndUpdateTargetPredicate() { throw new UnsupportedOperationException(); }
	public ActiveTargetGoal() {}
}
