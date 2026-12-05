package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.NoPenaltySolidTargeting;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public class FleeTask<E> extends MultiTickTask<E> {
	private static int MIN_RUN_TIME;
	private static int MAX_RUN_TIME;
	private static int HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	private static int WATER_SEARCH_RADIUS;
	private static int WATER_SEARCH_HEIGHT;
	private static int WIDE_ENTITY_WIDTH;
	private static float FLEE_HALF_PI;
	private float speed;
	private Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes;
	private Function<E, Vec3d> pathFinder;
	public FleeTask(float speed) { throw new UnsupportedOperationException(); }
	public FleeTask(float speed, int startHeight) { throw new UnsupportedOperationException(); }
	public FleeTask(float speed, Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes) { throw new UnsupportedOperationException(); }
	public FleeTask(float speed, Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes, Function<E, Vec3d> pathFinder) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	private Vec3d findTarget(E entity, ServerWorld world) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> findClosestWater(BlockView world, Entity entity) { throw new UnsupportedOperationException(); }
	public FleeTask() {}
}
