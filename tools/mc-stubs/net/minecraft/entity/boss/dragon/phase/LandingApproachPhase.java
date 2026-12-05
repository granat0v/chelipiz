package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.EndPortalFeature;
import org.jspecify.annotations.Nullable;

public class LandingApproachPhase extends AbstractPhase {
	private static TargetPredicate PLAYERS_IN_RANGE_PREDICATE;
	private static double MIN_PATH_DIST_SQ;
	private static double MAX_PATH_DIST_SQ;
	private static double APPROACH_RADIUS;
	private static double APPROACH_HEIGHT;
	private static float PATH_Y_RANDOM_RANGE;
	private Path path;
	private Vec3d pathTarget;
	public LandingApproachPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public PhaseType<LandingApproachPhase> getType() { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	private void updatePath(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void followPath() { throw new UnsupportedOperationException(); }
	public LandingApproachPhase() {}
}
