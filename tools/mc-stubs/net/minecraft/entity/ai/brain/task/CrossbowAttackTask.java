package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.CrossbowUser;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;

public class CrossbowAttackTask<E, T> extends MultiTickTask<E> {
	private static int RUN_TIME;
	private static int CHARGED_COOLDOWN_BASE;
	private static int CHARGED_COOLDOWN_VARIANCE;
	private int chargingCooldown;
	private CrossbowAttackTask.CrossbowState state;
	public CrossbowAttackTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	private void tickState(E entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private void setLookTarget(MobEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static LivingEntity getAttackTarget(LivingEntity entity) { throw new UnsupportedOperationException(); }
	enum CrossbowState {
		UNCHARGED, CHARGING, CHARGED, READY_TO_ATTACK;
	}
}
