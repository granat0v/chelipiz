package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class NearestItemsSensor extends Sensor<MobEntity> {
	private static double HORIZONTAL_RANGE;
	private static double VERTICAL_RANGE;
	public static int MAX_RANGE;
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, MobEntity entity) { throw new UnsupportedOperationException(); }
}
