package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;

public class DigTask<E> extends MultiTickTask<E> {
	private static float SOUND_VOLUME;
	private static float SOUND_PITCH;
	public DigTask(int duration) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public DigTask() {}
}
