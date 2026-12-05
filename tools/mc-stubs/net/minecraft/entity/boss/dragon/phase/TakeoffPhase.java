package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.EndPortalFeature;
import org.jspecify.annotations.Nullable;

public class TakeoffPhase extends AbstractPhase {
	private static double TAKEOFF_DISTANCE;
	private static double APPROACH_RADIUS;
	private static double APPROACH_HEIGHT;
	private static int OUTER_RING_SIZE;
	private static int INNER_RING_MASK;
	private static float PATH_Y_RANDOM_RANGE;
	private boolean shouldFindNewPath;
	private Path path;
	private Vec3d pathTarget;
	public TakeoffPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	private void updatePath() { throw new UnsupportedOperationException(); }
	private void followPath() { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	public PhaseType<TakeoffPhase> getType() { throw new UnsupportedOperationException(); }
	public TakeoffPhase() {}
}
