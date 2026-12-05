package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.WardenBrain;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Unit;

public class RoarTask extends MultiTickTask<WardenEntity> {
	private static int SOUND_DELAY;
	private static int ANGER_INCREASE;
	private static float ROAR_SOUND_VOLUME;
	private static float ROAR_SOUND_PITCH;
	public RoarTask() { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
}
