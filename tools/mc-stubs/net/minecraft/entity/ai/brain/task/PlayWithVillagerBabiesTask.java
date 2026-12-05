package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.LookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.MemoryQueryResult;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;

public class PlayWithVillagerBabiesTask {
	private static int HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	private static float WALK_SPEED;
	private static int MAX_BABY_INTERACTION_COUNT;
	private static int RUN_CHANCE;
	public static Task<PathAwareEntity> create() { throw new UnsupportedOperationException(); }
	private static void setPlayTarget(MemoryQueryResult<?, LivingEntity> interactionTarget, MemoryQueryResult<?, LookTarget> lookTarget, MemoryQueryResult<?, WalkTarget> walkTarget, LivingEntity baby) { throw new UnsupportedOperationException(); }
	private static Optional<LivingEntity> getLeastPopularBabyInteractionTarget(List<LivingEntity> babies) { throw new UnsupportedOperationException(); }
	private static Map<LivingEntity, Integer> getBabyInteractionTargetCounts(List<LivingEntity> babies) { throw new UnsupportedOperationException(); }
	private static LivingEntity getInteractionTarget(LivingEntity baby) { throw new UnsupportedOperationException(); }
	private static boolean hasInteractionTarget(LivingEntity baby) { throw new UnsupportedOperationException(); }
	private static boolean isInteractionTargetOf(LivingEntity entity, LivingEntity baby) { throw new UnsupportedOperationException(); }
}
