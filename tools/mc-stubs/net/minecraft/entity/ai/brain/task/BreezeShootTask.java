package net.minecraft.entity.ai.brain.task;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableMap;
import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.entity.projectile.BreezeWindChargeEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Unit;

public class BreezeShootTask extends MultiTickTask<BreezeEntity> {
	private static int MAX_SQUARED_RANGE;
	private static int BASE_PROJECTILE_DIVERGENCY;
	private static int PROJECTILE_DIVERGENCY_DIFFICULTY_MODIFIER;
	private static float PROJECTILE_SPEED;
	private static int SHOOT_CHARGING_EXPIRY;
	private static int RECOVER_EXPIRY;
	private static int SHOOT_COOLDOWN_EXPIRY;
	public BreezeShootTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, BreezeEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, BreezeEntity entity, long time) { throw new UnsupportedOperationException(); }
	private static boolean isTargetWithinRange(BreezeEntity breeze, LivingEntity target) { throw new UnsupportedOperationException(); }
}
