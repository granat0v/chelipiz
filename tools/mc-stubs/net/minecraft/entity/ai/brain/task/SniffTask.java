package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.WardenBrain;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;

public class SniffTask<E> extends MultiTickTask<E> {
	private static double HORIZONTAL_RADIUS;
	private static double VERTICAL_RADIUS;
	private static float SNIFF_SOUND_VOLUME;
	private static float SNIFF_SOUND_PITCH;
	public SniffTask(int runTime) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	public SniffTask() {}
}
