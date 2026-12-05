package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.passive.TameableEntity;
import org.jspecify.annotations.Nullable;

public class UntamedActiveTargetGoal<T> extends ActiveTargetGoal<T> {
	private TameableEntity tameable;
	public UntamedActiveTargetGoal(TameableEntity tameable, Class<T> targetClass, boolean checkVisibility, TargetPredicate.EntityPredicate targetPredicate) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public UntamedActiveTargetGoal() {}
}
