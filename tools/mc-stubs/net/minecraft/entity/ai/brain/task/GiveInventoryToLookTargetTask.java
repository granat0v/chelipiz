package net.minecraft.entity.ai.brain.task;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.InventoryOwner;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.LookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.AllayBrain;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class GiveInventoryToLookTargetTask<E> extends MultiTickTask<E> {
	private static int COMPLETION_RANGE;
	private static int ITEM_PICKUP_COOLDOWN_TICKS;
	private static long THROW_SOUND_INTERVAL;
	private static double THROW_SOUND_CHANCE;
	private static float THROW_VELOCITY_X;
	private static float THROW_VELOCITY_Y;
	private static float THROW_VELOCITY_Z;
	private static float THROW_SPREAD;
	private Function<LivingEntity, Optional<LookTarget>> lookTargetFunction;
	private float speed;
	public GiveInventoryToLookTargetTask(Function<LivingEntity, Optional<LookTarget>> lookTargetFunction, float speed, int runTime) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	private void triggerCriterion(LookTarget target, ItemStack stack, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean hasItemAndTarget(E entity) { throw new UnsupportedOperationException(); }
	private static Vec3d offsetTarget(LookTarget target) { throw new UnsupportedOperationException(); }
	public static void playThrowSound(LivingEntity entity, ItemStack stack, Vec3d target) { throw new UnsupportedOperationException(); }
	public GiveInventoryToLookTargetTask() {}
}
