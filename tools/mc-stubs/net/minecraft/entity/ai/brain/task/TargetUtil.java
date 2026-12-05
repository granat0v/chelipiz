package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.LookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Comparator;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

public class TargetUtil {
	private static int MAX_FIND_ATTEMPTS;
	public TargetUtil() { throw new UnsupportedOperationException(); }
	public static void lookAtAndWalkTowardsEachOther(LivingEntity first, LivingEntity second, float speed, int walkCompletionRange) { throw new UnsupportedOperationException(); }
	public static boolean canSee(Brain<?> brain, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static boolean canSee(Brain<?> brain, MemoryModuleType<? extends LivingEntity> memoryModuleType, EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	private static boolean canSee(Brain<?> brain, MemoryModuleType<? extends LivingEntity> memoryType, Predicate<LivingEntity> filter) { throw new UnsupportedOperationException(); }
	private static void lookAtEachOther(LivingEntity first, LivingEntity second) { throw new UnsupportedOperationException(); }
	public static void lookAt(LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static void walkTowardsEachOther(LivingEntity first, LivingEntity second, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public static void walkTowards(LivingEntity entity, Entity target, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public static void walkTowards(LivingEntity entity, BlockPos target, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public static void walkTowards(LivingEntity entity, LookTarget target, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public static void give(LivingEntity entity, ItemStack stack, Vec3d targetLocation) { throw new UnsupportedOperationException(); }
	public static void give(LivingEntity entity, ItemStack stack, Vec3d targetLocation, Vec3d velocityFactor, float yOffset) { throw new UnsupportedOperationException(); }
	public static ChunkSectionPos getPosClosestToOccupiedPointOfInterest(ServerWorld world, ChunkSectionPos center, int radius) { throw new UnsupportedOperationException(); }
	public static boolean isTargetWithinAttackRange(MobEntity mob, LivingEntity target, int rangedWeaponReachReduction) { throw new UnsupportedOperationException(); }
	public static boolean isNewTargetTooFar(LivingEntity source, LivingEntity target, double extraDistance) { throw new UnsupportedOperationException(); }
	public static boolean isVisibleInMemory(LivingEntity source, LivingEntity target) { throw new UnsupportedOperationException(); }
	public static LivingEntity getCloserEntity(LivingEntity source, Optional<LivingEntity> first, LivingEntity second) { throw new UnsupportedOperationException(); }
	public static LivingEntity getCloserEntity(LivingEntity source, LivingEntity first, LivingEntity second) { throw new UnsupportedOperationException(); }
	public static Optional<LivingEntity> getEntity(LivingEntity entity, MemoryModuleType<UUID> uuidMemoryModule) { throw new UnsupportedOperationException(); }
	public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange) { throw new UnsupportedOperationException(); }
	public static boolean hasBreedTarget(LivingEntity entity) { throw new UnsupportedOperationException(); }
}
