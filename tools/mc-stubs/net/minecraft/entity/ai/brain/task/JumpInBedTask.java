package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class JumpInBedTask extends MultiTickTask<MobEntity> {
	private static int MAX_TICKS_OUT_OF_BED;
	private static int MIN_JUMPS;
	private static int JUMP_COUNT_VARIANCE;
	private static int TICKS_BETWEEN_JUMPS;
	private float walkSpeed;
	private BlockPos bedPos;
	private int ticksOutOfBedUntilStopped;
	private int jumpsRemaining;
	private int ticksToNextJump;
	public JumpInBedTask(float walkSpeed) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, MobEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void setWalkTarget(MobEntity mob, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean shouldStartJumping(ServerWorld world, MobEntity mob) { throw new UnsupportedOperationException(); }
	private boolean isAboveBed(ServerWorld world, MobEntity mob) { throw new UnsupportedOperationException(); }
	private boolean isOnBed(ServerWorld world, MobEntity mob) { throw new UnsupportedOperationException(); }
	private boolean isBedAt(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> getNearestBed(MobEntity mob) { throw new UnsupportedOperationException(); }
	private boolean isBedGoneTooLong(ServerWorld world, MobEntity mob) { throw new UnsupportedOperationException(); }
	private boolean isDoneJumping(ServerWorld world, MobEntity mob) { throw new UnsupportedOperationException(); }
	public JumpInBedTask() {}
}
