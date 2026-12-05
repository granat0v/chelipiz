package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.EndPortalFeature;
import org.jspecify.annotations.Nullable;

public class DyingPhase extends AbstractPhase {
	private static int EXPLOSION_PARTICLE_INTERVAL;
	private static float EXPLOSION_SPREAD_XZ;
	private static float EXPLOSION_SPREAD_Y;
	private static double MIN_DIST_SQ;
	private static double MAX_DIST_SQ;
	private Vec3d target;
	private int ticks;
	public DyingPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void clientTick() { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public float getMaxYAcceleration() { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	public PhaseType<DyingPhase> getType() { throw new UnsupportedOperationException(); }
	public DyingPhase() {}
}
