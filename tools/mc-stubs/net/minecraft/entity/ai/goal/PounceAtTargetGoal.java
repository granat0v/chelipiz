package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.Vec3d;
import java.util.EnumSet;

public class PounceAtTargetGoal extends Goal {
	private static double MIN_POUNCE_DISTANCE_SQ;
	private static double MAX_POUNCE_DISTANCE_SQ;
	private static int POUNCE_CHANCE_TICKS;
	private static double HORIZONTAL_IMPULSE;
	private static double VELOCITY_CARRY;
	private static double MIN_DIRECTION_LENGTH_SQ;
	private MobEntity mob;
	private LivingEntity target;
	private float velocity;
	public PounceAtTargetGoal(MobEntity mob, float velocity) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public PounceAtTargetGoal() {}
}
