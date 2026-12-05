package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.BowItem;
import net.minecraft.item.Items;
import java.util.EnumSet;

public class BowAttackGoal<T> extends Goal {
	private static int STRAFE_RESET_TICKS;
	private static int MIN_SEEING_TICKS_TO_STOP;
	private static int MAX_UNSEEN_TICKS;
	private static int MIN_DRAW_TICKS;
	private static float STRAFE_CHANGE_CHANCE;
	private static float FAR_RANGE_FACTOR;
	private static float CLOSE_RANGE_FACTOR;
	private static float STRAFE_SPEED;
	private static float LOOK_ANGLE;
	private T actor;
	private double speed;
	private int attackInterval;
	private float squaredRange;
	private int cooldown;
	private int targetSeeingTicker;
	private boolean movingToLeft;
	private boolean backward;
	private int combatTicks;
	public BowAttackGoal(T actor, double speed, int attackInterval, float range) { throw new UnsupportedOperationException(); }
	public void setAttackInterval(int attackInterval) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	protected boolean isHoldingBow() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BowAttackGoal() {}
}
