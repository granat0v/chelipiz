package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.task.FindPointOfInterestTask;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraft.world.poi.PointOfInterestTypes;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class NearestBedSensor extends Sensor<MobEntity> {
	private static int REMEMBER_TIME;
	private static int MAX_TRIES;
	private static int MAX_EXPIRY_TIME;
	private static int BED_SEARCH_RADIUS;
	private Long2LongMap positionToExpiryTime;
	private int tries;
	private long expiryTime;
	public NearestBedSensor() { throw new UnsupportedOperationException(); }
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, MobEntity entity) { throw new UnsupportedOperationException(); }
}
