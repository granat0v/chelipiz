package net.minecraft.entity.ai.goal;

import com.google.common.collect.Lists;
import net.minecraft.block.DoorBlock;
import net.minecraft.entity.ai.FuzzyTargeting;
import net.minecraft.entity.ai.NavigationConditions;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.PointOfInterestTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.poi.PointOfInterestStorage;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;

public class MoveThroughVillageGoal extends Goal {
	private static int FUZZY_HORIZONTAL_RANGE;
	private static int FUZZY_VERTICAL_RANGE;
	private static int POI_NEAR_RADIUS;
	private static int POI_SEARCH_RADIUS;
	private static int FALLBACK_HORIZONTAL_RANGE;
	private static int MAX_VISITED_TARGETS;
	protected PathAwareEntity mob;
	private double speed;
	private Path targetPath;
	private BlockPos target;
	private boolean requiresNighttime;
	private List<BlockPos> visitedTargets;
	private int distance;
	private BooleanSupplier doorPassingThroughGetter;
	public MoveThroughVillageGoal(PathAwareEntity entity, double speed, boolean requiresNighttime, int distance, BooleanSupplier doorPassingThroughGetter) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	private boolean shouldVisit(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void forgetOldTarget() { throw new UnsupportedOperationException(); }
	public MoveThroughVillageGoal() {}
}
