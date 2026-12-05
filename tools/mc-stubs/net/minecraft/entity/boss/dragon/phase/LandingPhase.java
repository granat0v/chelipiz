package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.particle.DragonBreathParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.EndPortalFeature;
import org.jspecify.annotations.Nullable;

public class LandingPhase extends AbstractPhase {
	private static double LANDING_ARRIVAL_DIST_SQ;
	private static int BREATH_PARTICLE_COUNT;
	private static float BREATH_PARTICLE_SPREAD;
	private static float BREATH_PARTICLE_VERTICAL;
	private static float BREATH_ROTATION_STEP;
	private static float BREATH_INITIAL_ROTATION;
	private Vec3d target;
	public LandingPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void clientTick() { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public float getMaxYAcceleration() { throw new UnsupportedOperationException(); }
	public float getYawAcceleration() { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	public PhaseType<LandingPhase> getType() { throw new UnsupportedOperationException(); }
	public LandingPhase() {}
}
