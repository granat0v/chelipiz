package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.EndPortalFeature;
import org.jspecify.annotations.Nullable;

public class HoldingPatternPhase extends AbstractPhase {
	private static TargetPredicate PLAYERS_IN_RANGE_PREDICATE;
	private static double MIN_PATH_DIST_SQ;
	private static double MAX_PATH_DIST_SQ;
	private static double PLAYER_DIST_SCALE;
	private static double DEFAULT_PLAYER_DIST;
	private static int PATH_DIRECTION_CHANGE_CHANCE;
	private static int PATH_DIRECTION_OFFSET;
	private static int OUTER_RING_SIZE;
	private static int INNER_RING_MASK;
	private static float PATH_Y_RANDOM_RANGE;
	private Path path;
	private Vec3d pathTarget;
	private boolean shouldFindNewPath;
	public HoldingPatternPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public PhaseType<HoldingPatternPhase> getType() { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	private void tickInRange(ServerWorld world) { throw new UnsupportedOperationException(); }
	private int normalizeNodeIndex(int nodeIdx) { throw new UnsupportedOperationException(); }
	private void strafePlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void followPath() { throw new UnsupportedOperationException(); }
	public void crystalDestroyed(EndCrystalEntity crystal, BlockPos pos, DamageSource source, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public HoldingPatternPhase() {}
}
