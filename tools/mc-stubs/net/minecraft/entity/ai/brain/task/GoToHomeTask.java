package net.minecraft.entity.ai.brain.task;

import org.apache.commons.lang3.tuple.Pair;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraft.world.poi.PointOfInterestTypes;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.mutable.MutableLong;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GoToHomeTask {
	private static int POI_EXPIRY;
	private static int MAX_TRIES;
	private static int RUN_TIME;
	private static double MIN_DISTANCE_SQ;
	private static int SEARCH_RADIUS;
	public static Task<PathAwareEntity> create(float speed) { throw new UnsupportedOperationException(); }
}
