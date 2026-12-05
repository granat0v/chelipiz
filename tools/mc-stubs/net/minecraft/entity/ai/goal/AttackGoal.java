package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import java.util.EnumSet;

public class AttackGoal extends Goal {
	private static double MAX_TRACK_DISTANCE_SQ;
	private static double CLOSE_RANGE_SQ;
	private static double SPEED_NORMAL;
	private static double SPEED_CLOSE;
	private static double SPEED_VERY_CLOSE;
	private static int ATTACK_COOLDOWN;
	private MobEntity mob;
	private LivingEntity target;
	private int cooldown;
	public AttackGoal(MobEntity mob) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public AttackGoal() {}
}
