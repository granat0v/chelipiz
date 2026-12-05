package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class LeapingChargeTask extends MultiTickTask<MobEntity> {
	public static int RUN_TIME;
	private static float LANDING_VELOCITY_DAMPEN_XZ;
	private static float LANDING_SOUND_VOLUME;
	private UniformIntProvider cooldownRange;
	private SoundEvent sound;
	public LeapingChargeTask(UniformIntProvider cooldownRange, SoundEvent sound) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	public LeapingChargeTask() {}
}
