package net.minecraft.entity.ai.goal;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.KineticWeaponComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.Optional;

public class ChargeKineticWeaponGoal<T> extends Goal {
	static int MIN_CHARGE_START_DISTANCE;
	static int MAX_CHARGE_START_DISTANCE;
	static int MIN_ATTACK_DISTANCE;
	static int MAX_ATTACK_DISTANCE;
	static double CHARGING_TIME_TICKS;
	private T entity;
	private ChargeKineticWeaponGoal.Data data;
	public double speed;
	public double targetFollowingSpeed;
	public float maxSquaredDistanceToTarget;
	public float minSquaredDistanceToTarget;
	public ChargeKineticWeaponGoal(T entity, double speed, double targetFollowingSpeed, float maxDistanceToTarget, float minDistanceToTarget) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	private boolean canAttack() { throw new UnsupportedOperationException(); }
	private int getUseGoalTicks() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class Data {
		private int remainingUseTicks;
		public int chargeTicks;
		public Vec3d startPos;
		public boolean charged;
		public boolean isIdle() { throw new UnsupportedOperationException(); }
		public void setRemainingUseTicks(int remainingUseTicks) { throw new UnsupportedOperationException(); }
		public boolean canStartCharging() { throw new UnsupportedOperationException(); }
		public boolean finishedCharging() { throw new UnsupportedOperationException(); }
	}
	public ChargeKineticWeaponGoal() {}
}
