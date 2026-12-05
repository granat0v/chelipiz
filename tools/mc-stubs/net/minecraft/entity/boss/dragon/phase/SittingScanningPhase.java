package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class SittingScanningPhase extends AbstractSittingPhase {
	private static int DURATION;
	private static int ATTACK_TRIGGER_TICKS;
	private static double CLOSE_PLAYER_HORIZONTAL_RANGE;
	private static double CLOSE_PLAYER_HEIGHT_RANGE;
	private static double FAR_PLAYER_RANGE;
	private static float MAX_YAW_DELTA;
	private static float MAX_DIST_FOR_FULL_TURN;
	private static float ALIGNMENT_THRESHOLD;
	private static float YAW_DAMPING;
	private static TargetPredicate PLAYER_WITHIN_RANGE_PREDICATE;
	private TargetPredicate closePlayerPredicate;
	private int ticks;
	public SittingScanningPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void trackPlayer(LivingEntity player) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public PhaseType<SittingScanningPhase> getType() { throw new UnsupportedOperationException(); }
	public SittingScanningPhase() {}
}
