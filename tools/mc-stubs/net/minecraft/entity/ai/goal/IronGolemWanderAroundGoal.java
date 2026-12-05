package net.minecraft.entity.ai.goal;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.poi.PointOfInterest;
import net.minecraft.world.poi.PointOfInterestStorage;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.Collectors;

public class IronGolemWanderAroundGoal extends WanderAroundGoal {
	private static int CHUNK_RANGE;
	private static int ENTITY_COLLISION_RANGE;
	private static int HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	private static float RANDOM_WANDER_CHANCE;
	private static float VILLAGER_PRIORITY_THRESHOLD;
	public IronGolemWanderAroundGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
	protected Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
	private Vec3d findRandomInRange() { throw new UnsupportedOperationException(); }
	private Vec3d findVillagerPos() { throw new UnsupportedOperationException(); }
	private Vec3d findRandomBlockPos() { throw new UnsupportedOperationException(); }
	private ChunkSectionPos findRandomChunkPos() { throw new UnsupportedOperationException(); }
	private BlockPos findRandomPosInChunk(ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	private boolean canVillagerSummonGolem(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	public IronGolemWanderAroundGoal() {}
}
