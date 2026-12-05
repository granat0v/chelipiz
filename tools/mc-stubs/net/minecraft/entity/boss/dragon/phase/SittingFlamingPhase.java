package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.DragonBreathParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class SittingFlamingPhase extends AbstractSittingPhase {
	private static int DURATION;
	private static int MAX_TIMES_RUN;
	private static int BREATH_SPAWN_TICK;
	private static int BREATH_PARTICLE_GROUPS;
	private static int BREATH_PARTICLE_STREAMS;
	private static float BREATH_SPREAD;
	private static float BREATH_VERTICAL;
	private static float BREATH_ROTATION_STEP;
	private static float BREATH_INITIAL_ROTATION;
	private static float CLOUD_RADIUS;
	private static float CLOUD_POTION_SCALE;
	private static double CLOUD_FORWARD_OFFSET;
	private int ticks;
	private int timesRun;
	private AreaEffectCloudEntity dragonBreathCloud;
	public SittingFlamingPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void clientTick() { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public void endPhase() { throw new UnsupportedOperationException(); }
	public PhaseType<SittingFlamingPhase> getType() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public SittingFlamingPhase() {}
}
