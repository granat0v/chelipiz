package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class FarmerVillagerTask extends MultiTickTask<VillagerEntity> {
	private static int MAX_RUN_TIME;
	private static long RESPONSE_COOLDOWN;
	private static long NEXT_TARGET_COOLDOWN;
	private static double REACH_DISTANCE;
	public static float WALK_SPEED;
	private BlockPos currentTarget;
	private long nextResponseTime;
	private int ticksRan;
	private List<BlockPos> targetPositions;
	public FarmerVillagerTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	private BlockPos chooseRandomTarget(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean isSuitableTarget(BlockPos pos, ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void tryPlantSeed(ServerWorld world, VillagerEntity entity, BlockState airState) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
}
