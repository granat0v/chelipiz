package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.passive.TameableEntity;
import java.util.EnumSet;

public class TrackOwnerAttackerGoal extends TrackTargetGoal {
	private TameableEntity tameable;
	private LivingEntity attacker;
	private int lastAttackedTime;
	public TrackOwnerAttackerGoal(TameableEntity tameable) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public TrackOwnerAttackerGoal() {}
}
