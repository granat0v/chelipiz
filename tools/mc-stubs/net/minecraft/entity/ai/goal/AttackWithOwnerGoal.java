package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.passive.TameableEntity;
import java.util.EnumSet;

public class AttackWithOwnerGoal extends TrackTargetGoal {
	private TameableEntity tameable;
	private LivingEntity attacking;
	private int lastAttackTime;
	public AttackWithOwnerGoal(TameableEntity tameable) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public AttackWithOwnerGoal() {}
}
