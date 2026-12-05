package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.HoglinEntity;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class HoglinSpecificSensor extends Sensor<HoglinEntity> {
	private static int REPELLENT_SEARCH_RADIUS_XZ;
	private static int REPELLENT_SEARCH_RADIUS_Y;
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, HoglinEntity entity) { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> findNearestWarpedFungus(ServerWorld world, HoglinEntity hoglin) { throw new UnsupportedOperationException(); }
}
