package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.BoneMealItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import java.util.Optional;

public class BoneMealTask extends MultiTickTask<VillagerEntity> {
	private static int MAX_DURATION;
	private static long COOLDOWN_TICKS;
	private static int BONE_MEAL_INTERVAL;
	private static int BONE_MEAL_WALK_SPEED_FACTOR;
	private static float BONE_MEAL_WALK_SPEED;
	private static int BONE_MEAL_NEXT_TICK_DELAY;
	private static int WORLD_EVENT_BONE_MEAL;
	private static int BONE_MEAL_PARTICLE_COUNT;
	private static double BONE_MEAL_REACH_DISTANCE;
	private long startTime;
	private long lastEndEntityAge;
	private int duration;
	private Optional<BlockPos> pos;
	public BoneMealTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> findBoneMealPos(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	private boolean canBoneMeal(BlockPos pos, ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void addLookWalkTargets(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
}
