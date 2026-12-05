package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class FrogEatEntityTask extends MultiTickTask<FrogEntity> {
	public static int RUN_TIME;
	public static int CATCH_DURATION;
	public static int EAT_DURATION;
	public static int UNREACHABLE_TONGUE_TARGETS_START_TIME;
	public static int MAX_UNREACHABLE_TONGUE_TARGETS;
	private static float MAX_TONGUE_DISTANCE;
	private static float PULL_VELOCITY_MULTIPLIER;
	private static float APPROACH_SPEED;
	private static float SOUND_VOLUME;
	private static float SOUND_PITCH;
	private int eatTick;
	private int moveToTargetTick;
	private SoundEvent tongueSound;
	private SoundEvent eatSound;
	private Phase phase;
	public FrogEatEntityTask(SoundEvent tongueSound, SoundEvent eatSound) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, FrogEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, FrogEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void eat(ServerWorld world, FrogEntity frog) { throw new UnsupportedOperationException(); }
	private boolean isTargetReachable(FrogEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private void markTargetAsUnreachable(FrogEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	enum Phase {
		MOVE_TO_TARGET, CATCH_ANIMATION, EAT_ANIMATION, DONE;
	}
	public FrogEatEntityTask() {}
}
