package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public class PrepareRamTask<E> extends MultiTickTask<E> {
	public static int RUN_TIME;
	private static double RAM_TARGET_OFFSET;
	private static byte STATUS_CANCEL_RAM;
	private static byte STATUS_START_PREPARE;
	private ToIntFunction<E> cooldownFactory;
	private int minRamDistance;
	private int maxRamDistance;
	private float speed;
	private TargetPredicate targetPredicate;
	private int prepareTime;
	private Function<E, SoundEvent> soundFactory;
	private Optional<Long> prepareStartTime;
	private Optional<PrepareRamTask.Ram> ram;
	public PrepareRamTask(ToIntFunction<E> cooldownFactory, int minDistance, int maxDistance, float speed, TargetPredicate targetPredicate, int prepareTime, Function<E, SoundEvent> soundFactory) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	private Vec3d calculateRamTarget(BlockPos start, BlockPos end) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> findRamStart(PathAwareEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private boolean canReach(PathAwareEntity entity, BlockPos target) { throw new UnsupportedOperationException(); }
	private void findRam(PathAwareEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	public record Ram(BlockPos start, BlockPos end, LivingEntity entity) {
	}
	public PrepareRamTask() {}
}
