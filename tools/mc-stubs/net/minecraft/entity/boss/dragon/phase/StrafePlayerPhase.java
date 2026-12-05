package net.minecraft.entity.boss.dragon.phase;

import com.mojang.logging.LogUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.projectile.DragonFireballEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class StrafePlayerPhase extends AbstractPhase {
	private static Logger LOGGER;
	private static int FIREBALL_SIGHT_TICKS;
	private static double MIN_PATH_DIST_SQ;
	private static double MAX_PATH_DIST_SQ;
	private static double FIREBALL_SIGHT_RANGE_SQ;
	private static double FIREBALL_ALIGNMENT_THRESHOLD;
	private static double FIREBALL_OFFSET;
	private static double HEIGHT_APPROACH_MIN;
	private static double HEIGHT_APPROACH_SCALE;
	private static double HEIGHT_APPROACH_MAX;
	private static int PATH_DIRECTION_CHANGE_CHANCE;
	private static int PATH_DIRECTION_OFFSET;
	private static int OUTER_RING_SIZE;
	private static int INNER_RING_MASK;
	private static float PATH_Y_RANDOM_RANGE;
	private static int WORLD_EVENT_FIREBALL;
	private int seenTargetTicks;
	private Path path;
	private Vec3d pathTarget;
	private LivingEntity target;
	private boolean shouldFindNewPath;
	public StrafePlayerPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tryFireFireball(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void updatePath() { throw new UnsupportedOperationException(); }
	private void followPath() { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public void setTargetEntity(LivingEntity targetEntity) { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	public PhaseType<StrafePlayerPhase> getType() { throw new UnsupportedOperationException(); }
	public StrafePlayerPhase() {}
}
