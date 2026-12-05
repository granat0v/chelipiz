package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.GlobalPos;
import java.util.Optional;

public class VillagerWorkTask extends MultiTickTask<VillagerEntity> {
	private static int RUN_TIME;
	private static double MAX_DISTANCE;
	private static int WORK_CHANCE;
	private long lastCheckedTime;
	public VillagerWorkTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void performAdditionalWork(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
}
