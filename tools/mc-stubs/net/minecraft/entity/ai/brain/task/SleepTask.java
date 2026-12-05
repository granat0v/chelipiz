package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class SleepTask extends MultiTickTask<LivingEntity> {
	public static int RUN_TIME;
	private static long WAKE_COOLDOWN;
	private static long WAKE_DELAY;
	private static double BED_PROXIMITY;
	private static double SLEEP_PROXIMITY;
	private static double SLEEP_HEIGHT_OFFSET;
	private long startTime;
	public SleepTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
}
