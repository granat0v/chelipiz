package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.Hand;
import java.util.EnumSet;

public class MeleeAttackGoal extends Goal {
	private static long ATTACK_INTERVAL_TICKS;
	private static int PATH_UPDATE_BASE;
	private static int PATH_UPDATE_JITTER;
	private static int PATH_UPDATE_FAR_BONUS;
	private static int PATH_UPDATE_MID_BONUS;
	private static int PATH_UPDATE_FAIL_BONUS;
	private static double FAR_DISTANCE_SQ;
	private static double MID_DISTANCE_SQ;
	private static double FLEE_SPEED_THRESHOLD_SQ;
	private static float RANDOM_RETARGET_CHANCE;
	private static float LOOK_YAW_CHANGE;
	private static float LOOK_PITCH_CHANGE;
	protected PathAwareEntity mob;
	private double speed;
	private boolean pauseWhenMobIdle;
	private Path path;
	private double lastTargetX;
	private double lastTargetY;
	private double lastTargetZ;
	private int updateCountdownTicks;
	private int cooldown;
	private long lastUpdateTime;
	public MeleeAttackGoal(PathAwareEntity mob, double speed, boolean pauseWhenMobIdle) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void attack(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected void resetCooldown() { throw new UnsupportedOperationException(); }
	protected boolean isCooledDown() { throw new UnsupportedOperationException(); }
	protected boolean canAttack(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected int getCooldown() { throw new UnsupportedOperationException(); }
	protected int getMaxCooldown() { throw new UnsupportedOperationException(); }
	public MeleeAttackGoal() {}
}
