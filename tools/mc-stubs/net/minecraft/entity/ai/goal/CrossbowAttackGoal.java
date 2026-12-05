package net.minecraft.entity.ai.goal;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.CrossbowUser;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import java.util.EnumSet;

public class CrossbowAttackGoal<T> extends Goal {
	public static UniformIntProvider COOLDOWN_RANGE;
	private static int MIN_SEEING_TICKS;
	private static int CHARGED_WAIT_BASE;
	private static float LOOK_ANGLE;
	private static double CHARGED_SPEED_FACTOR;
	private T actor;
	private Stage stage;
	private double speed;
	private float squaredRange;
	private int seeingTargetTicker;
	private int chargedTicksLeft;
	private int cooldown;
	public CrossbowAttackGoal(T actor, double speed, float range) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	private boolean isEntityHoldingCrossbow() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	private boolean hasAliveTarget() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean isUncharged() { throw new UnsupportedOperationException(); }
	enum Stage {
		UNCHARGED, CHARGING, CHARGED, READY_TO_ATTACK;
	}
	public CrossbowAttackGoal() {}
}
