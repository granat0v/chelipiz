package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.collection.Weighting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.LongJumpUtil;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LongJumpTask<E> extends MultiTickTask<E> {
	protected static int MAX_TARGET_SEARCH_TIME;
	private static int JUMP_WINDUP_TIME;
	protected static int PATHING_DISTANCE;
	private static int RUN_TIME;
	private static List<Integer> JUMP_ANGLES;
	private UniformIntProvider cooldownRange;
	protected int verticalRange;
	protected int horizontalRange;
	protected float maxRange;
	protected List<LongJumpTask.Target> potentialTargets;
	protected Optional<Vec3d> startPos;
	protected Vec3d currentTarget;
	protected int targetSearchTime;
	protected long targetPickedTime;
	private Function<E, SoundEvent> entityToSound;
	private BiPredicate<E, BlockPos> jumpToPredicate;
	public LongJumpTask(UniformIntProvider cooldownRange, int verticalRange, int horizontalRange, float maxRange, Function<E, SoundEvent> entityToSound) { throw new UnsupportedOperationException(); }
	public LongJumpTask(UniformIntProvider cooldownRange, int verticalRange, int horizontalRange, float maxRange, Function<E, SoundEvent> entityToSound, BiPredicate<E, BlockPos> jumpToPredicate) { throw new UnsupportedOperationException(); }
	public static <E extends MobEntity>boolean shouldJumpTo(E entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, MobEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void pickTarget(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected Optional<LongJumpTask.Target> removeRandomTarget(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean canJumpTo(ServerWorld world, E entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected Vec3d getJumpingVelocity(MobEntity entity, Vec3d targetPos) { throw new UnsupportedOperationException(); }
	public record Target(BlockPos pos, int weight) {
	}
	public LongJumpTask() {}
}
