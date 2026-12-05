package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class ProjectileAttackGoal extends Goal {
	private static int COOLDOWN_UNSET;
	private static int MIN_SEEN_TICKS;
	private static float LOOK_ANGLE;
	private static float MIN_POWER;
	private MobEntity mob;
	private RangedAttackMob owner;
	private LivingEntity target;
	private int updateCountdownTicks;
	private double mobSpeed;
	private int seenTargetTicks;
	private int minIntervalTicks;
	private int maxIntervalTicks;
	private float maxShootRange;
	private float squaredMaxShootRange;
	public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int intervalTicks, float maxShootRange) { throw new UnsupportedOperationException(); }
	public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int minIntervalTicks, int maxIntervalTicks, float maxShootRange) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ProjectileAttackGoal() {}
}
